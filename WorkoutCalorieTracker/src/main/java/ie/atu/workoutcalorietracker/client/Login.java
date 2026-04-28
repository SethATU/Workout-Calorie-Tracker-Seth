package ie.atu.workoutcalorietracker.client;

import ie.atu.workoutcalorietracker.Model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "loginDetails", url="http://localhost:8082")
public interface Login {
    @PostMapping("/auth/login")
    Long loginUser(@RequestBody User user);
}
