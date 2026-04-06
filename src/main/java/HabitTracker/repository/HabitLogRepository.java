package HabitTracker.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import HabitTracker.entity.HabitLog;

public interface HabitLogRepository extends JpaRepository<HabitLog, Long> {

    List<HabitLog> findByHabitId(Long habitId);

    List<HabitLog> findByHabitIdAndCompletedDate(Long habitId, LocalDate completedDate);
}
