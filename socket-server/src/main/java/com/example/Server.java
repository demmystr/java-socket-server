package com.example;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Server {

    private final Map<String, ActiveClient> clients = new ConcurrentHashMap<>();
    private int clientCounter = 1;

    public static void main(String[] args) {
        new Server().startServer();
    }

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("[SERVER] Сервер запущено на порту 5000");

            while (true) {
                Socket socket = serverSocket.accept();

                String clientName = "client-" + clientCounter++;
                ActiveClient activeClient = new ActiveClient(clientName, socket);
                clients.put(clientName, activeClient);

                System.out.println("[SERVER] " + clientName + " успішно підключився");

                new Thread(new ClientHandler(activeClient, this)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void removeClient(ActiveClient client) {
        clients.remove(client.getName());
        System.out.println("[SERVER] " + client.getName() + " видалено зі списку активних");
    }
}
