package org.example.tg.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegistrationDto {
    private String userTag;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;
}
