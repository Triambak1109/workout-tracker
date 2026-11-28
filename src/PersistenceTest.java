
import java.time.LocalDate;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.io.IOException;

public class PersistenceTest {

    private static void check(String test, boolean passed) {
        if (!passed) {
            throw new AssertionError("FAILED: " + test);
        }

        System.out.println("PASS: " + test);
    }

    public static void main(String[] args) throws IOException {
        // Temporary files prevent tests from changing real user data.
        Path directory = Files.createTempDirectory("workout-test");
        Path planFile = directory.resolve("plan.csv");
        Path historyFile = directory.resolve("history.csv");

        try {
            WorkoutPlan plan = new WorkoutPlan();
            WorkoutTracker tracker = new WorkoutTracker();

            check("Missing plan handled",
                    !plan.loadPlan(planFile));

            tracker.loadHistory(historyFile);

            LocalDate monday = LocalDate.of(2026, 11, 23);
            LocalDate tuesday = monday.plusDays(1);
            LocalDate wednesday = monday.plusDays(2);

            check("Missing history handled",
                    tracker.getStreak(monday) == 0);

            Scanner input = new Scanner(
                    "Chest\nBack\nRest\nLegs\nShoulders\nCardio\nRest\n");

            plan.createPlan(input);
            input.close();

            plan.savePlan(planFile);

            WorkoutPlan restoredPlan = new WorkoutPlan();

            check("Saved plan loaded",
                    restoredPlan.loadPlan(planFile));

            Path secondPlan = directory.resolve("restored.csv");
            restoredPlan.savePlan(secondPlan);

            check("All seven activities preserved",
                    Files.readAllLines(planFile).equals(
                            Files.readAllLines(secondPlan)));

            tracker.markCompleted(monday, "Chest");
            tracker.markCompleted(tuesday, "Back");
            tracker.markCompleted(wednesday, "Rest");

            tracker.saveHistory(historyFile);

            WorkoutTracker restoredTracker = new WorkoutTracker();
            restoredTracker.loadHistory(historyFile);

            check("Streak preserved after loading",
                    restoredTracker.getStreak(wednesday) == 3);

            check("Weekly workout count preserved",
                    restoredTracker.getWeeklyWorkouts(wednesday) == 2);

            check("Duplicate activity prevented after loading",
                    !restoredTracker.markCompleted(wednesday, "Rest"));

            Files.write(planFile,
                    Arrays.asList("Invalid plan"),
                    StandardCharsets.UTF_8);

            boolean invalidPlanHandled = false;

            try {
                restoredPlan.loadPlan(planFile);
            } catch (IOException e) {
                invalidPlanHandled = true;
            }

            check("Corrupted plan detected", invalidPlanHandled);

            System.out.println("\nAll persistence tests passed!");

        } finally {
            Files.deleteIfExists(planFile);
            Files.deleteIfExists(historyFile);
            Files.deleteIfExists(directory.resolve("restored.csv"));
            Files.deleteIfExists(directory);
        }
    }
}
