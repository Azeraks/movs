package com.azera.movs.exercise_05.adapter.controller.in.websocket;

import com.azera.movs.exercise_05.adapter.controller.in.dto.BroadcastMessage;
import com.azera.movs.exercise_05.adapter.controller.in.dto.UserCreatedEvent;
import com.azera.movs.exercise_05.adapter.controller.in.dto.UserDeletedEvent;
import com.azera.movs.exercise_05.application.port.out.WebSocketNotification;
import com.azera.movs.exercise_05.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@RequiredArgsConstructor
public class WebSocketController extends TextWebSocketHandler implements WebSocketNotification {

    private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();
    private final ObjectMapper objectMapper;


    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sessions.put(session.getId(), session);
        System.out.println("Client: " + session.getId());
    }

    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        sessions.remove(session.getId());
    }

    public void broadcast(BroadcastMessage message) {
        for(WebSocketSession s : sessions.values()) {
            try {
                s.sendMessage(new TextMessage(objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(message)));
            } catch(IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void notifyUserCreated(UserCreatedEvent event) {
        BroadcastMessage message = new BroadcastMessage(event.userId(), Operation.ADDED, event.time());
        this.broadcast(message);
    }

    @Override
    public void notifyUserDeleted(UserDeletedEvent event) {
        BroadcastMessage message = new BroadcastMessage(event.userId(), Operation.DELETED, event.time());
        this.broadcast(message);
    }
}
