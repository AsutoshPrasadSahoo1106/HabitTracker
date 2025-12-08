package com.example.HabitTracker.repository;

import com.example.HabitTracker.entity.Habit;
import com.example.HabitTracker.entity.HabitLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface HabitLogRepository extends JpaRepository<HabitLog,Long > {
    List<HabitLog> findByHabitOrderByDateDesc(Habit habit);

    boolean existsByHabitAndDate(Habit habit, LocalDate date);

    List<HabitLog> findByHabitAndDateBetweenOrderByDateAsc(
            Habit habit,
            LocalDate start,
            LocalDate end
    );
}
