package ie.atu.workoutcalorietracker.Controller;

import ie.atu.workoutcalorietracker.Model.Calore;
import ie.atu.workoutcalorietracker.Model.User;
import ie.atu.workoutcalorietracker.Services.CalorieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/calories")
public class CalorieController {

    private final CalorieService service;
    public CalorieController(CalorieService service) {this.service = service;}

    @PostMapping("/create")
    public ResponseEntity<Calore> createCalore(
            @Valid @RequestBody Calore calorie, @RequestParam String username, @RequestParam String password) {
        Long id = service.loginDetails(username, password);
        Calore newCalore = service.createCalore(calorie, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCalore);
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<Calore>> getAllCalories() {return ResponseEntity.ok(service.getAllCalores());}

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteCalore(@PathVariable Long id){
        service.getCaloreById(id);
        service.deleteCalorie(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Calore> getCaloreById(@PathVariable Long id){
        return ResponseEntity.ok(service.getCaloreById(id));
    }

    @GetMapping("/date-created/{date}")
    public ResponseEntity<List<Calore>> getCaloriesByDate(@PathVariable LocalDate date){
        return ResponseEntity.ok(service.getCaloresByDate(date));
    }

    @GetMapping("/item/{item}")
    public ResponseEntity<List<Calore>> getCaloriesByItem(@PathVariable String item){
        return ResponseEntity.ok(service.getCaloreByItem(item));
    }

    @GetMapping("/account")
    public ResponseEntity<List<Calore>> getCaloreByUid(@RequestParam String username, String password) {
        Long id = service.loginDetails(username, password);
        return ResponseEntity.ok(service.getCaloreByUid(id));
    }



}
