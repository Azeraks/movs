package com.azera.movs.exercise_05.adapter.controller.in.messages;

import com.azera.movs.exercise_05.adapter.controller.in.dto.UserCreatedEvent;
import com.azera.movs.exercise_05.adapter.controller.in.dto.UserDeletedEvent;
import com.azera.movs.exercise_05.adapter.controller.in.websocket.WebSocketController;
import com.azera.movs.exercise_05.application.port.out.WebSocketNotification;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class RabbitMQInputAdapter {

    private final WebSocketNotification webSocketNotification;
    private final ObjectMapper objectMapper;

    @RabbitListener(queues = "#{queue.name}")
    public void handleUserManagement(Message message) {
        String routingKey = message.getMessageProperties().getReceivedRoutingKey();

        switch(routingKey) {
            case "user.created" -> {
                UserCreatedEvent event = objectMapper.readValue(message.getBody(), UserCreatedEvent.class);
                webSocketNotification.notifyUserCreated(event);
            }
            case "user.deleted" -> {
                UserDeletedEvent event = objectMapper.readValue(message.getBody(), UserDeletedEvent.class);
                webSocketNotification.notifyUserDeleted(event);
            }
            default -> throw new IllegalArgumentException("Unknown routing key: " + routingKey);
        }
    }
}
