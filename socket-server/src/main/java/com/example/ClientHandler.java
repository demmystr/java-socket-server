package com.example;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final ActiveClient client;
    private final Server server;

    public ClientHandler(ActiveClient client, Server server) {
        this.client = client;
        this.server = server;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getSocket().getInputStream()));

            String message;
            while ((message = in.readLine()) != null) {

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("[SERVER] " + client.getName() + " відключається...");
                    server.removeClient(client);
                    client.getSocket().close();
                    break;
                }

                System.out.println("[" + client.getName() + "]: " + message);
            }

        } catch (IOException e) {
            System.out.println("[SERVER] Клієнт розірвав з'єднання: " + client.getName());
            server.removeClient(client);
        }
    }
}
