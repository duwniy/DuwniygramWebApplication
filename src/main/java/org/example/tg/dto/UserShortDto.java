package org.example.tg.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserShortDto {
    private Long id;
    private String userTag;
    private String firstName;
    private String lastName;
    private String avatarUrl;
    private boolean isOnline;

}
