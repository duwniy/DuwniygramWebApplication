package org.example.tg.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "chat")
public class Chat {
    @Id
    private Long id;


}
