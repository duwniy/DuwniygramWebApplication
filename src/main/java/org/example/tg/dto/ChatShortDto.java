package org.example.tg.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.tg.model.Chat;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatShortDto {
    private Long id;
    private String name;
    private Chat.ChatType type;
    private String avatarUrl;
}
