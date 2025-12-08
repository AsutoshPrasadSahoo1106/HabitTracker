package com.example.HabitTracker.service;

import com.example.HabitTracker.entity.Habit;
import com.example.HabitTracker.entity.HabitLog;
import com.example.HabitTracker.repository.HabitLogRepository;
import com.example.HabitTracker.repository.HabitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitService {

    private final HabitRepository habitRepository;
    private final HabitLogRepository habitLogRepository;

    public Habit createHabit(Habit habit) {
        return habitRepository.save(habit);
    }


    public List<Habit> getAllHabits() {
        return habitRepository.findAll();
    }

    public HabitLog logHabit(Long habitId, LocalDate date, HabitLog.Status status, String note) {
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        if (habitLogRepository.existsByHabitAndDate(habit, date)) {
            throw new RuntimeException("Log already exists for this date");
        }

        HabitLog log = HabitLog.builder()
                .habit(habit)
                .date(date)
                .status(status)
                .note(note)
                .build();

        return habitLogRepository.save(log);
    }

    public List<HabitLog> getLogs(Long habitId, LocalDate start, LocalDate end) {
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        return habitLogRepository.findByHabitAndDateBetweenOrderByDateAsc(habit, start, end);
    }

    public int getCurrentStreak(Long habitId) {
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        List<HabitLog> logs = habitLogRepository.findByHabitOrderByDateDesc(habit);

        int streak = 0;
        LocalDate expectedDate = LocalDate.now();

        for (HabitLog log : logs) {
            if (log.getStatus() != HabitLog.Status.DONE) continue;

            if (log.getDate().isEqual(expectedDate)) {
                streak++;
                expectedDate = expectedDate.minusDays(1);
            } else if (log.getDate().isBefore(expectedDate)) {
                break;
            }
        }
        return streak;
    }
}
