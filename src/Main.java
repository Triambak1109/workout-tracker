import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WorkoutPlan plan = new WorkoutPlan();
        boolean running = true;

        System.out.println("Welcome to Workout Tracker!");

        if (!plan.createPlan(scanner)) {
            scanner.close();
            return;
        }

        plan.displayReminder();

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. View weekly workout plan");
            System.out.println("2. View today's workout");
            System.out.println("3. View daily reminder");
            System.out.println("4. Exit");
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
