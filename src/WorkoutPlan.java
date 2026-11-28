import java.time.LocalDate;
import java.util.Scanner;

public class WorkoutPlan {
    private String[] workouts;
    private final String[] days = {
            "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"
    };

    public WorkoutPlan() {
        workouts = new String[7];
    }

    public boolean createPlan(Scanner scanner) {
        System.out.println("\nCreate your weekly workout plan");
        System.out.println("Enter Rest for any rest days.");

        for (int i = 0; i < days.length; i++) {
            while (true) {
                System.out.print(days[i] + ": ");

                if (!scanner.hasNextLine()) {
                    return false;
                }

                String activity = scanner.nextLine().trim();

                if (activity.isEmpty()) {
                    System.out.println("Activity cannot be empty.");
                } else {
                    workouts[i] = activity;
                    break;
                }
            }
        }

        System.out.println("\nWorkout plan created successfully!");
        return true;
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

    public void displayReminder() {
        String activity = getTodaysWorkout();

        System.out.println("\n--- Daily Reminder ---");
        System.out.println("Date: " + LocalDate.now());

        if (activity.equalsIgnoreCase("Rest")) {
            System.out.println("Today is a rest day. Take time to recover!");
        } else {
            System.out.println("Today's scheduled workout: " + activity);
            System.out.println("Remember to complete your workout today!");
        }
    }
}
