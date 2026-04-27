package com.nexign.demo_llm.model.enumerate;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;

import java.util.Arrays;

@Getter
public enum AIRole {
    USER("user") {
        @Override
        public Message getMessage(String prompt) {
            return new UserMessage(prompt);
        }
    }, ASSISTANT("assistant") {
        @Override
        public Message getMessage(String prompt) {
            return new AssistantMessage(prompt);
        }
    }, SYSTEM("system") {
        @Override
        public Message getMessage(String prompt) {
            return new SystemMessage(prompt);
        }
    };
    private String value;

    AIRole(String value) {
        this.value = value;
    }

    public static AIRole getRole(String roleName) {
        return Arrays.stream(AIRole.values())
                .filter(role -> role.name().equals(roleName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid role name: " + roleName));
    }

    public abstract Message getMessage(String prompt);

}
