package com.websocket.model;

import lombok.Data;

@Data
public class ChatMessage {

    private String sender;

    private String message;
}