package com.nexign.demo_llm.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "ai_chat")
public class AiChat {
    @Id
    private UUID id;
    @OrderBy("createdAt ASC")
    @OneToMany(mappedBy = "aiChat", fetch = FetchType.EAGER, orphanRemoval = true)
    private List<AiChatMessages> chatMessages = new ArrayList<>();
    @CreationTimestamp
    private ZonedDateTime createdAt;
    @UpdateTimestamp
    private ZonedDateTime updatedAt;
}
