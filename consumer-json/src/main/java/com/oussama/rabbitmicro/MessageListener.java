package com.oussama.rabbitmicro;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class MessageListener {

    private final CopyOnWriteArrayList<CustomMessage> received = new CopyOnWriteArrayList<>();

    @RabbitListener(queues = MQConfig.QUEUE)
    public void listener(CustomMessage message) {
        received.add(message);
        System.out.println("MESSAGE RECU => " + message);
    }

    public CopyOnWriteArrayList<CustomMessage> getReceived() {
        return received;
    }
}
