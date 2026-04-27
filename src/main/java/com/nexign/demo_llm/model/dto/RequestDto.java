package com.nexign.demo_llm.model.dto;


import java.util.UUID;

public record RequestDto(UUID chatId, String question) {
}
