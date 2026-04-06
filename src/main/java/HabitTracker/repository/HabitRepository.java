package HabitTracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import HabitTracker.entity.Habit;

public interface HabitRepository extends JpaRepository<Habit, Long> {
    List<Habit> findByUserId(Long userId);
}