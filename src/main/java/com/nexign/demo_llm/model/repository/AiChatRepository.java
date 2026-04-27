package com.nexign.demo_llm.model.repository;

import com.nexign.demo_llm.model.entity.AiChat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AiChatRepository extends JpaRepository<AiChat, UUID> {
}