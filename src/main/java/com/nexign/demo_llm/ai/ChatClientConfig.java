package com.nexign.demo_llm.ai;

import com.nexign.demo_llm.service.AiChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.validation.Valid;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class ChatClientConfig {

    private final AiChatService aiChatService;
    @Value("${app.maxMessages}")
    private int maxMesages;


    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
        return chatClientBuilder
                .defaultAdvisors(
                        addCharMemory(1)
                )
                .defaultOptions(
                        OllamaChatOptions.builder()
                                .temperature(0.7)
                                .build()
                )
                .build();
    }

    private Advisor addCharMemory(int order) {
        return MessageChatMemoryAdvisor.builder(getPostgresChatMemory())
                .order(order)
                .build();
    }

    private ChatMemory getPostgresChatMemory() {
        return PostrgresChatMemoryImpl.builder()
                .maxMessages(maxMesages)
                .aiChatService(aiChatService)
                .build();
    }
}
