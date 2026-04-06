package HabitTracker.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import HabitTracker.entity.Habit;
import HabitTracker.entity.HabitLog;
import HabitTracker.repository.HabitLogRepository;
import HabitTracker.repository.HabitRepository;

@RestController
@RequestMapping("/habits")
public class HabitController {

    @Autowired
    private HabitRepository habitRepository;

    // Add Habit
    @PostMapping("/add")
    public Habit addHabit(@RequestBody Habit habit) {
        habit.setCreatedDate(LocalDate.now());
        return habitRepository.save(habit);
    }

    // Get Habits by User
    @GetMapping("/user/{userId}")
    public List<Habit> getHabitsByUser(@PathVariable Long userId) {
        return habitRepository.findByUserId(userId);
    }

    @Autowired
    private HabitLogRepository habitLogRepository;

    @PostMapping("/complete/{habitId}")
    public String completeHabit(@PathVariable Long habitId) {

        LocalDate today = LocalDate.now();

        // Check if already completed today
        List<HabitLog> logs = habitLogRepository
                .findByHabitIdAndCompletedDate(habitId, today);

        if (!logs.isEmpty()) {
            return "Already completed today!";
        }

        HabitLog log = new HabitLog(habitId, today);
        habitLogRepository.save(log);

        return "Habit marked as completed for today!";
    }

    @GetMapping("/streak/{habitId}")
    public int getStreak(@PathVariable Long habitId) {

        List<HabitLog> logs = habitLogRepository.findByHabitId(habitId);

        // Sort logs by date descending
        logs.sort((a, b) -> b.getCompletedDate().compareTo(a.getCompletedDate()));

        int streak = 0;
        LocalDate today = LocalDate.now();

        for (HabitLog log : logs) {

            if (log.getCompletedDate().equals(today)) {
                streak++;
                today = today.minusDays(1);
            } else {
                break;
            }
        }

        return streak;
    }
}

