package HabitTracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import HabitTracker.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
