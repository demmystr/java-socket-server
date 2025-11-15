package com.example;

import java.net.Socket;
import java.time.LocalDateTime;

public class ActiveClient {
    private final String name;
    private final LocalDateTime connectionTime;
    private final Socket socket;

    public ActiveClient(String name, Socket socket) {
        this.name = name;
        this.socket = socket;
        this.connectionTime = LocalDateTime.now();
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getConnectionTime() {
        return connectionTime;
    }

    public Socket getSocket() {
        return socket;
    }
}
