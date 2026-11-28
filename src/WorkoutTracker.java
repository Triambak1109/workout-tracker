
import java.time.LocalDate;
import java.util.ArrayList;

public class WorkoutTracker {

    private final ArrayList<LocalDate> completedActivities;
    private final ArrayList<LocalDate> completedWorkouts;

    public WorkoutTracker() {
        completedActivities = new ArrayList<>();
        completedWorkouts = new ArrayList<>();
    }

    public boolean markCompleted(LocalDate date, String activity) {
        // Prevent the same day from being counted more than once.
        if (completedActivities.contains(date)) {
            return false;
        }

        completedActivities.add(date);

        // Rest days count toward consistency but not workout totals.
        if (!activity.equalsIgnoreCase("Rest")) {
            completedWorkouts.add(date);
        }

        return true;
    }

    public int getStreak(LocalDate today) {
        int streak = 0;
        LocalDate date = today;

        // An unfinished current day should not break an existing
        // streak because the user still has time to complete it.
        if (!completedActivities.contains(date)) {
            date = date.minusDays(1);
        }

        while (completedActivities.contains(date)) {
            streak++;
            date = date.minusDays(1);
        }

        return streak;
    }

    public int getWeeklyWorkouts(LocalDate today) {
        int count = 0;

        LocalDate startOfWeek = today.minusDays(
                today.getDayOfWeek().getValue() - 1);

        for (LocalDate date : completedWorkouts) {
            if (!date.isBefore(startOfWeek)
                    && !date.isAfter(today)) {
                count++;
            }
        }

        return count;
    }

    public void displayProgress() {
        LocalDate today = LocalDate.now();

        System.out.println("\n--- Workout Progress ---");
        System.out.println("Current streak: "
                + getStreak(today) + " day(s)");
        System.out.println("Workouts completed this week: "
                + getWeeklyWorkouts(today));
    }
}