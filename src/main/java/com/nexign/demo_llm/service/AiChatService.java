package com.nexign.demo_llm.service;

import com.nexign.demo_llm.model.entity.AiChat;

import java.util.UUID;

public interface AiChatService {
    AiChat createChat(UUID id);
    AiChat getChatById(UUID id);
    AiChat saveChat(AiChat aiChat);
}
