package com.websocket.repository;

import com.websocket.model.ChatMessage;
import org.springframework.stereotype.Repository;

@Repository
public class ChatRepository {

    public ChatMessage save(ChatMessage message){

        System.out.println("Saving Into Database");

        return message;

    }

}