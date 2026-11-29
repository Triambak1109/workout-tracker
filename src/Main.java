import java.util.Scanner;
import java.time.LocalDate;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

// Entry point that connects the workout plan, progress tracker and terminal menu.
public class Main {

    private static final Path PLAN_FILE =
            Paths.get("data", "workout-plan.csv");
    private static final Path HISTORY_FILE =
            Paths.get("data", "workout-history.csv");

    // Loads saved data (or creates a plan on first launch), then runs the menu.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WorkoutPlan plan = new WorkoutPlan();
        WorkoutTracker tracker = new WorkoutTracker();
        boolean running = true;
        System.out.println("Welcome to Workout Tracker!");

        // Restore previous progress before accepting any new activity.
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
            displayMenu();
            if (!scanner.hasNextLine()) {
                break;
            }

            // Reading choices as text avoids crashes when users enter letters.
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
                    completeActivity(scanner, plan, tracker);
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
            System.out.println(
                    "Unable to save progress before exiting.");
            System.out.println(e.getMessage());
        }

        System.out.println("Goodbye!");
        scanner.close();
    }

    // Displays the available actions so the main loop can focus on handling choices.
    private static void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. View weekly workout plan");
        System.out.println("2. View today's workout");
        System.out.println("3. View daily reminder");
        System.out.println("4. Mark today's activity as completed");
        System.out.println("5. View workout progress");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    // Records today's activity, asks for duration only on workout days,
    // and saves the updated progress immediately.
    private static void completeActivity(Scanner scanner,
                                         WorkoutPlan plan,
                                         WorkoutTracker tracker) {
        LocalDate today = LocalDate.now();
        String activity = plan.getTodaysWorkout();

        // Check before requesting duration to avoid recording the same workout twice.
        if (tracker.isCompleted(today)) {
            System.out.println(
                    "Today's activity is already completed.");
            return;
        }
        int duration = 0;

        if (!activity.equalsIgnoreCase("Rest")) {
            System.out.println("Today's workout: " + activity);
            duration = readDuration(scanner);
            if (duration == -1) {
                System.out.println(
                        "Workout completion cancelled.");
                return;
            }
        }

        boolean completed = tracker.markCompleted(
                today, activity, duration);
        if (completed) {
            System.out.println(
                    "Today's activity marked as completed!");
            if (duration > 0) {
                System.out.println(
                        "Workout duration recorded: "
                                + duration + " minutes");
            }
            try {
                tracker.saveHistory(HISTORY_FILE);
            } catch (IOException e) {
                System.out.println(
                        "Unable to save workout history.");
                System.out.println(e.getMessage());
            }
            tracker.displayProgress();
        }
    }

    // Repeats the prompt until a positive whole number is entered.
    // Returns -1 if input closes, so an unfinished workout is not recorded.
    private static int readDuration(Scanner scanner) {
        while (true) {
            System.out.print(
                    "Enter workout duration in minutes: ");
            if (!scanner.hasNextLine()) {
                return -1;
            }
            String input = scanner.nextLine().trim();
            try {
                int duration = Integer.parseInt(input);
                if (duration > 0) {
                    return duration;
                }
                System.out.println(
                        "Duration must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a valid whole number.");
            }
        }
    }
}