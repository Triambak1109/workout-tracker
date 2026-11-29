
import java.time.LocalDate;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.io.IOException;

public class DurationTest {

    private static void check(String test, boolean passed) {
        if (!passed) {
            throw new AssertionError("FAILED: " + test);
        }

        System.out.println("PASS: " + test);
    }

    public static void main(String[] args) throws IOException {
        WorkoutTracker tracker = new WorkoutTracker();

        LocalDate monday = LocalDate.of(2026, 11, 23);
        LocalDate tuesday = monday.plusDays(1);
        LocalDate wednesday = monday.plusDays(2);
        LocalDate thursday = monday.plusDays(3);

        check("Initial weekly duration is zero",
                tracker.getWeeklyDuration(monday) == 0);

        check("Valid workout duration accepted",
                tracker.markCompleted(monday, "Chest", 45));

        check("Individual workout duration recorded",
                tracker.getWorkoutDuration(monday) == 45);

        tracker.markCompleted(tuesday, "Back", 60);

        check("Weekly duration calculated correctly",
                tracker.getWeeklyDuration(tuesday) == 105);

        check("Rest day accepted without duration",
                tracker.markCompleted(wednesday, "Rest", 0));

        check("Rest day excluded from weekly duration",
                tracker.getWeeklyDuration(wednesday) == 105);

        check("Duplicate workout rejected",
                !tracker.markCompleted(monday, "Chest", 90));

        check("Original duration remains unchanged",
                tracker.getWorkoutDuration(monday) == 45);

        check("Negative duration rejected",
                !tracker.markCompleted(thursday, "Legs", -20));

        check("Zero workout duration rejected",
                !tracker.markCompleted(thursday, "Legs", 0));

        check("Nonzero rest day duration rejected",
                !tracker.markCompleted(thursday, "Rest", 20));

        check("Invalid durations do not mark activity completed",
                !tracker.isCompleted(thursday));

        check("Original streak functionality preserved",
                tracker.getStreak(wednesday) == 3);

        check("Original weekly workout count preserved",
                tracker.getWeeklyWorkouts(wednesday) == 2);

        check("Weekly duration resets on Monday",
                tracker.getWeeklyDuration(monday.plusDays(7)) == 0);

        Path historyFile = Files.createTempFile(
                "duration-test", ".csv");

        try {
            tracker.saveHistory(historyFile);

            WorkoutTracker restoredTracker = new WorkoutTracker();
            restoredTracker.loadHistory(historyFile);

            check("Individual duration preserved after loading",
                    restoredTracker.getWorkoutDuration(monday) == 45);

            check("Weekly duration preserved after loading",
                    restoredTracker.getWeeklyDuration(wednesday) == 105);

            check("Streak preserved after loading",
                    restoredTracker.getStreak(wednesday) == 3);

            // Verify that files created by the original MVP
            // can still be loaded without losing workout history.
            Files.write(historyFile, Arrays.asList(
                            monday + ",true",
                            tuesday + ",true",
                            wednesday + ",false"),
                    StandardCharsets.UTF_8);

            WorkoutTracker legacyTracker = new WorkoutTracker();
            legacyTracker.loadHistory(historyFile);

            check("Original MVP history loads correctly",
                    legacyTracker.getWeeklyWorkouts(wednesday) == 2);

            check("Original MVP streak preserved",
                    legacyTracker.getStreak(wednesday) == 3);

            check("Unknown durations do not inflate totals",
                    legacyTracker.getWeeklyDuration(wednesday) == 0);

            System.out.println("\nAll duration tests passed!");

        } finally {
            Files.deleteIfExists(historyFile);
        }
    }
}
