package com.nexign.demo_llm.service.impl;

import com.nexign.demo_llm.model.entity.AiChat;
import com.nexign.demo_llm.model.repository.AiChatRepository;
import com.nexign.demo_llm.service.AiChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AiChatServiceImpl implements AiChatService {
    private final AiChatRepository aiChatRepository;

    @Override
    public AiChat createChat(UUID id) {
        return aiChatRepository.save(AiChat.builder()
                        .id(id == null ? UUID.randomUUID() : id)
                        .build());
    }

    @Override
    public AiChat getChatById(UUID id) {
        return aiChatRepository.findById(id).orElseGet(() -> createChat(id));
    }

    @Override
    public AiChat saveChat(AiChat aiChat) {
        return aiChatRepository.save(aiChat);
    }
}
