import java.time.LocalDate;

public class WorkoutPlan {
    private String[] workouts;
    private final String[] days = {
            "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"
    };

    public WorkoutPlan() {
        workouts = new String[] {
                "Chest",
                "Back",
                "Rest",
                "Legs",
                "Shoulders",
                "Cardio",
                "Rest"
        };
    }

    public void displayPlan() {
        System.out.println("\nWeekly Workout Plan");
        for (int i = 0; i < days.length; i++) {
            System.out.println(days[i] + ": " + workouts[i]);
        }
    }

    public String getTodaysWorkout() {
        // LocalDate numbers weekdays from 1 to 7,
        // while Java array indices start at 0.
        int dayIndex = LocalDate.now().getDayOfWeek().getValue() - 1;
        return workouts[dayIndex];
    }
}
