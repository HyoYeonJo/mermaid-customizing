package com.plgrim.pca;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.concurrent.ConcurrentHashMap;

@Component
public class WebSocketHandler extends TextWebSocketHandler {

    private static final ConcurrentHashMap<String, WebSocketSession> CLIENTS = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        CLIENTS.put(session.getId(), session);
        System.out.println(CLIENTS);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        CLIENTS.remove(session.getId());
        System.out.println(CLIENTS);
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        // 메세지 유입 소켓
        String id = session.getId();
        // 메세지 전달
        CLIENTS.entrySet().forEach( arg->{
            //if(!arg.getKey().equals(id)) { // 소켓 선별
                try {
                    System.out.println(message);
                    arg.getValue().sendMessage(message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            //}
        });


    }
}