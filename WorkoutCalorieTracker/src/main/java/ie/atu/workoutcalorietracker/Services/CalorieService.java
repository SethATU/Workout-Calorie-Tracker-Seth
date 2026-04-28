package ie.atu.workoutcalorietracker.Services;

import ie.atu.workoutcalorietracker.Model.Calore;
import ie.atu.workoutcalorietracker.Model.User;
import ie.atu.workoutcalorietracker.client.Login;
import ie.atu.workoutcalorietracker.repository.CalorieRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CalorieService {
    private final CalorieRepo repo;
    private final Login login;

    public CalorieService(CalorieRepo repo, Login login) {
        this.repo = repo;
        this.login = login;
    }

    public Calore createCalore(Calore calore, Long id) {
        calore.setLoginID(id);
        repo.save(calore);
        return calore;
    }

    public List<Calore> getAllCalores() {return repo.findAll();}

    public void deleteCalorie(Long id) {
        if(!repo.exsitsById(id)){
            throw new RuntimeException("Calorie not found");
        }
        repo.deleteById(id);
    }

    public Calore getCaloreById(Long id) {
        return repo.findById(id).orElseThrow(() ->new RuntimeException("Calorie not found"));
    }

    public List<Calore> getCaloresByDate(LocalDate date) {return repo.findByDate(date);}

    public List<Calore> getCaloreByItem(String item) {return repo.findByItem(item);}

    public List<Calore> getCaloreByUid(Long uid) {return repo.findByUid(uid);}

    public Long loginDetails(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        return Login.loginUser(user);
    }
}
