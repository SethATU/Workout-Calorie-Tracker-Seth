package ie.atu.workoutcalorietracker.repository;

import ie.atu.workoutcalorietracker.Model.Calore;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CalorieRepo extends JpaRepository<Calore, Long> {
    List<Calore> findByDate(LocalDate date);
    List<Calore> findByItem(String item);
    List<Calore> findByUid(Long Uid);
}
