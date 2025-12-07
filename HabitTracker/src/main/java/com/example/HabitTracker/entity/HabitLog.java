package com.example.HabitTracker.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class HabitLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Habit habit;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String note;

    public enum Status {
        DONE,
        SKIPPED
    }
}

