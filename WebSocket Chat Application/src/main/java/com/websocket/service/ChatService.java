package com.websocket.service;

import com.websocket.model.ChatMessage;
import com.websocket.repository.ChatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    @Autowired
    private ChatRepository repository;

    public ChatMessage processMessage(ChatMessage message){

        System.out.println("Business Logic Started");

        if(message.getMessage().isBlank()){

            message.setMessage("Empty Message");

        }

        repository.save(message);

        System.out.println("Business Logic Finished");

        return message;

    }

}