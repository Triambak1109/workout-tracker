
import java.util.Scanner;
import java.time.LocalDate;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    private static final Path PLAN_FILE =
            Paths.get("data", "workout-plan.csv");

    private static final Path HISTORY_FILE =
            Paths.get("data", "workout-history.csv");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WorkoutPlan plan = new WorkoutPlan();
        WorkoutTracker tracker = new WorkoutTracker();
        boolean running = true;

        System.out.println("Welcome to Workout Tracker!");

        try {
            tracker.loadHistory(HISTORY_FILE);

            if (plan.loadPlan(PLAN_FILE)) {
                System.out.println("Saved workout plan loaded!");
            } else {
                if (!plan.createPlan(scanner)) {
                    scanner.close();
                    return;
                }

                plan.savePlan(PLAN_FILE);
            }
        } catch (IOException e) {
            System.out.println("Unable to load or save workout data.");
            System.out.println(e.getMessage());
            scanner.close();
            return;
        }

        plan.displayReminder();

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. View weekly workout plan");
            System.out.println("2. View today's workout");
            System.out.println("3. View daily reminder");
            System.out.println("4. Mark today's activity as completed");
            System.out.println("5. View workout progress");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    plan.displayPlan();
                    break;

                case "2":
                    System.out.println("Today's activity: "
                            + plan.getTodaysWorkout());
                    break;

                case "3":
                    plan.displayReminder();
                    break;

                case "4":
                    boolean completed = tracker.markCompleted(
                            LocalDate.now(), plan.getTodaysWorkout());

                    if (completed) {
                        System.out.println(
                                "Today's activity marked as completed!");

                        try {
                            tracker.saveHistory(HISTORY_FILE);
                        } catch (IOException e) {
                            System.out.println(
                                    "Unable to save workout history.");
                            System.out.println(e.getMessage());
                        }

                        tracker.displayProgress();
                    } else {
                        System.out.println(
                                "Today's activity is already completed.");
                    }
                    break;

                case "5":
                    tracker.displayProgress();
                    break;

                case "6":
                    running = false;
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Please try again.");
            }
        }
        // Retry saving on exit in case an earlier save failed.
        try {
            tracker.saveHistory(HISTORY_FILE);
            System.out.println("Workout progress saved!");
        } catch (IOException e) {
            System.out.println("Unable to save progress before exiting.");
            System.out.println(e.getMessage());
        }

        System.out.println("Goodbye!");
        scanner.close();
    }
}


