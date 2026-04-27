package com.nexign.demo_llm.model.entity;

import com.nexign.demo_llm.model.enumerate.AIRole;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.ai.chat.messages.Message;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "ai_chat_messages")
public class AiChatMessages {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chat_id", nullable = false)
    private AiChat aiChat;
    @Column(name = "text", columnDefinition = "TEXT")
    private String text;
    @Enumerated(EnumType.STRING)
    @Column(name = "ai_role", nullable = false)
    private AIRole aiRole;
    @CreationTimestamp
    private ZonedDateTime createdAt;

    public Message toMessage() {
        return aiRole.getMessage(text);
    }
}
