package com.nexign.demo_llm.model.repository;

import com.nexign.demo_llm.model.entity.AiChatMessages;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AiChatMessagesRepository extends JpaRepository<AiChatMessages, UUID> {
}