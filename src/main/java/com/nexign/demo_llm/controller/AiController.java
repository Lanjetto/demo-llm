package com.nexign.demo_llm.controller;

import com.nexign.demo_llm.model.dto.RequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AiController {
    private final ChatClient chatClient;

    @PostMapping("/ask")
    public String ask(@RequestBody RequestDto requestDto) {
        return chatClient.prompt()
                .advisors(advisorSpec ->
                        advisorSpec.param(ChatMemory.CONVERSATION_ID, requestDto.chatId()))
                .user(requestDto.question())
                .call()
                .content();
    }
}
