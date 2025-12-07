package com.example.HabitTracker.entity;

import jakarta.persistence.*;
import jdk.jfr.Frequency;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Habit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private  String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private Frequency frequency;

    private LocalDateTime createdAt;
    private Boolean active;

    public enum  Frequency{
        DAILY,
        WEEKLY
    }

    @PrePersist
    public void prePersist(){
        if(createdAt == null) createdAt = LocalDateTime.now();
        if(active == null) active = true;
    }
}
