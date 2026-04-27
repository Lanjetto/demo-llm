package com.nexign.demo_llm.ai;

import com.nexign.demo_llm.model.entity.AiChat;
import com.nexign.demo_llm.model.entity.AiChatMessages;
import com.nexign.demo_llm.model.enumerate.AIRole;
import com.nexign.demo_llm.service.AiChatService;
import lombok.Builder;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;

import java.util.List;
import java.util.UUID;


@Builder
public class PostrgresChatMemoryImpl implements ChatMemory {
    private AiChatService aiChatService;
    private int maxMessages;

    @Override
    public void add(String conversationId, List<Message> messages) {
        var chat = aiChatService.getChatById(UUID.fromString(conversationId));

        chat.getChatMessages().addAll(
                messages.stream()
                        .filter(message -> chat.getChatMessages().stream()
                                .noneMatch(existing ->
                                           existing.getText().equals(message.getText()) &&
                                           existing.getAiRole() == AIRole.getRole(message.getMessageType().name())))
                        .map(message -> AiChatMessages.builder()
                                .aiChat(chat)
                                .text(message.getText())
                                .aiRole( AIRole.getRole(message.getMessageType().name()))
                                .build())
                        .toList());
        aiChatService.saveChat(chat);
    }

    @Override
    public List<Message> get(String conversationId) {
        AiChat chat = aiChatService.getChatById(UUID.fromString(conversationId));

        return chat.getChatMessages().stream()
                .skip(Math.max(0, chat.getChatMessages().size() - maxMessages))
                .map(AiChatMessages::toMessage)
                .limit(maxMessages)
                .toList();
    }

    @Override
    public void clear(String conversationId) {
        //not implemented

    }
}
