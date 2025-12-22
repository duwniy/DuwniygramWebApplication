package org.example.tg.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.tg.model.Chat;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatResponseDto {
    private Long id;
    private String name;
    private Chat.ChatType type;
    private String description;
    private String avatarUrl;
    private Long createdBy;
    private LocalDateTime createdAt;
}
