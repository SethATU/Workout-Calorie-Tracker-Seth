package ie.atu.workoutcalorietracker.Exception;

public class IntakeNotFoundException extends RuntimeException{
    public IntakeNotFoundException(String itemNotFound) {
        super(itemNotFound);
    }
}
