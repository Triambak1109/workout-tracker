
import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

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
                } else if (activity.contains(",")) {
                    System.out.println("Please avoid commas in activity names.");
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
        // Weekdays are numbered from 1 to 7, but array indices
        // start at 0.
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

    public void savePlan(Path file) throws IOException {
        ArrayList<String> lines = new ArrayList<>();

        for (int i = 0; i < days.length; i++) {
            lines.add(days[i] + "," + workouts[i]);
        }

        Files.createDirectories(file.toAbsolutePath().getParent());
        Files.write(file, lines, StandardCharsets.UTF_8);
    }

    public boolean loadPlan(Path file) throws IOException {
        if (Files.notExists(file)) {
            return false;
        }

        List<String> lines = Files.readAllLines(
                file, StandardCharsets.UTF_8);

        if (lines.size() != 7) {
            throw new IOException("Saved workout plan must contain seven days.");
        }

        String[] loadedWorkouts = new String[7];

        for (int i = 0; i < days.length; i++) {
            String[] parts = lines.get(i).split(",", -1);

            if (parts.length != 2
                    || !parts[0].equals(days[i])
                    || parts[1].trim().isEmpty()) {
                throw new IOException("Invalid workout plan entry.");
            }

            loadedWorkouts[i] = parts[1].trim();
        }

        // Replace the existing plan only after every entry is validated.
        workouts = loadedWorkouts;

        return true;
    }
}

