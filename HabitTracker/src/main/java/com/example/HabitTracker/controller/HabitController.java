package com.example.HabitTracker.controller;

import com.example.HabitTracker.entity.Habit;
import com.example.HabitTracker.entity.HabitLog;
import com.example.HabitTracker.service.HabitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/habits")
@RequiredArgsConstructor
public class HabitController {

    private final HabitService habitService;

    @PostMapping
    public Habit createHabit(@RequestBody Habit habit) {
        return habitService.createHabit(habit);
    }

    @GetMapping
    public List<Habit> getAllHabits() {
        return habitService.getAllHabits();
    }

    @PostMapping("/{habitId}/logs")
    public HabitLog logHabit(
            @PathVariable Long habitId,
            @RequestBody Map<String, String> body
    ) {
        LocalDate date = LocalDate.parse(body.getOrDefault("date", LocalDate.now().toString()));
        HabitLog.Status status = HabitLog.Status.valueOf(body.getOrDefault("status", "DONE"));
        String note = body.getOrDefault("note", null);

        return habitService.logHabit(habitId, date, status, note);
    }

    @GetMapping("/{habitId}/logs")
    public List<HabitLog> getLogs(
            @PathVariable Long habitId,
            @RequestParam String start,
            @RequestParam String end
    ) {
        return habitService.getLogs(habitId, LocalDate.parse(start), LocalDate.parse(end));
    }


    @GetMapping("/{habitId}/streak")
    public Map<String, Integer> getCurrentStreak(@PathVariable Long habitId) {
        int streak = habitService.getCurrentStreak(habitId);
        return Map.of("currentStreak", streak);
    }
}
