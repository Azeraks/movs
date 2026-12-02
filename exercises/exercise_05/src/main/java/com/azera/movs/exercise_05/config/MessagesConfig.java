package com.azera.movs.exercise_05.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class MessagesConfig {

    @Bean
    Queue queue() { return new Queue("notififactions"); }
    @Bean
    DirectExchange exchange() { return new DirectExchange("user.events"); }
    @Bean
    Binding webSocketBinding(DirectExchange exchange, Queue q) {
        return BindingBuilder.bind(q).to(exchange).with("user.*");
    }
}
