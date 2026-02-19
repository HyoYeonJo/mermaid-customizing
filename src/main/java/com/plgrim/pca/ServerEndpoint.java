package com.plgrim.pca;

import jakarta.websocket.*;
import org.springframework.messaging.Message;

import java.io.IOException;

@jakarta.websocket.server.ServerEndpoint(value = "/app")
public class ServerEndpoint {

    @OnOpen
    public void onOpen(Session session) throws IOException {
        // Get session and WebSocket connection
        System.out.println(session);
    }

    @OnMessage
    public void onMessage(Session session, Message message) throws IOException {
        // Handle new messages
        System.out.println(session);
    }

    @OnClose
    public void onClose(Session session) throws IOException {
        // WebSocket connection closes
        System.out.println(session);
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        // Do error handling here
        System.out.println(session);
    }
}