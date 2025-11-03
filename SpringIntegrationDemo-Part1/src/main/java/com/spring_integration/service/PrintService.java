package com.spring_integration.service;

import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;

public class PrintService{
    public PrintService() {
    }

    public Message<?> print(Message<String> message){
        return MessageBuilder.withPayload(message.getPayload()).build();
    }
}
