
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WorkoutPlan plan = new WorkoutPlan();
        boolean running = true;

        System.out.println("Welcome to Workout Tracker!");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. View weekly workout plan");
            System.out.println("2. View today's workout");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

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
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
