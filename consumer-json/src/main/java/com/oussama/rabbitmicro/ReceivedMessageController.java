package com.oussama.rabbitmicro;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ReceivedMessageController {

    private final MessageListener listener;

    public ReceivedMessageController(MessageListener listener) {
        this.listener = listener;
    }

    @GetMapping("/received")
    public List<CustomMessage> received() {
        return listener.getReceived();
    }

    @GetMapping("/health")
    public String health() {
        return "UP";
    }
}
