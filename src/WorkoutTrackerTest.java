
import java.time.LocalDate;

public class WorkoutTrackerTest {

    private static void check(String test, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(test + ": expected "
                    + expected + ", got " + actual);
        }

        System.out.println("PASS: " + test);
    }

    public static void main(String[] args) {
        WorkoutTracker tracker = new WorkoutTracker();

        LocalDate monday = LocalDate.of(2026, 11, 23);
        LocalDate tuesday = monday.plusDays(1);
        LocalDate wednesday = monday.plusDays(2);
        LocalDate thursday = monday.plusDays(3);
        LocalDate friday = monday.plusDays(4);

        check("Initial streak", 0, tracker.getStreak(monday));
        check("Initial weekly count", 0,
                tracker.getWeeklyWorkouts(monday));

        tracker.markCompleted(monday, "Chest");
        tracker.markCompleted(tuesday, "Back");
        tracker.markCompleted(wednesday, "Rest");

        check("Three consecutive days", 3,
                tracker.getStreak(wednesday));

        check("Rest excluded from workout count", 2,
                tracker.getWeeklyWorkouts(wednesday));

        tracker.markCompleted(wednesday, "Rest");

        check("Duplicate completion prevention", 3,
                tracker.getStreak(wednesday));

        check("Unfinished current day", 3,
                tracker.getStreak(thursday));

        // Thursday was missed, so the streak should reset on Friday.
        check("Missed day resets streak", 0,
                tracker.getStreak(friday));

        tracker.markCompleted(friday, "Legs");

        check("New streak after missed day", 1,
                tracker.getStreak(friday));

        check("Weekly workout count", 3,
                tracker.getWeeklyWorkouts(friday));

        LocalDate nextMonday = monday.plusDays(7);

        check("New week resets weekly count", 0,
                tracker.getWeeklyWorkouts(nextMonday));

        tracker.markCompleted(nextMonday, "Chest");
        tracker.markCompleted(nextMonday, "Chest");

        check("Duplicate workout prevention", 1,
                tracker.getWeeklyWorkouts(nextMonday));

        System.out.println("\nAll tests passed!");
    }
}
