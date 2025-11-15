package com.example;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000)) {

            System.out.println("[CLIENT] Підключено до сервера.");

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("> Введіть команду: ");
                String cmd = scanner.nextLine();

                out.println(cmd);

                if (cmd.equalsIgnoreCase("exit")) {
                    System.out.println("[CLIENT] Ви відключились.");
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("[CLIENT] Помилка підключення.");
        }
    }
}
