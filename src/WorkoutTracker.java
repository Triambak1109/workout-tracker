
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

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

    public void saveHistory(Path file) throws IOException {
        ArrayList<String> lines = new ArrayList<>();

        for (LocalDate date : completedActivities) {
            boolean isWorkout = completedWorkouts.contains(date);
            lines.add(date + "," + isWorkout);
        }

        Files.createDirectories(file.toAbsolutePath().getParent());
        Files.write(file, lines, StandardCharsets.UTF_8);
    }

    public void loadHistory(Path file) throws IOException {
        if (Files.notExists(file)) {
            return;
        }

        List<String> lines = Files.readAllLines(
                file, StandardCharsets.UTF_8);

        ArrayList<LocalDate> loadedActivities = new ArrayList<>();
        ArrayList<LocalDate> loadedWorkouts = new ArrayList<>();

        for (String line : lines) {
            String[] parts = line.split(",", -1);

            if (parts.length != 2) {
                throw new IOException("Invalid workout history entry.");
            }

            LocalDate date;

            try {
                date = LocalDate.parse(parts[0]);
            } catch (DateTimeParseException e) {
                throw new IOException("Invalid date in workout history.", e);
            }

            if (!parts[1].equals("true")
                    && !parts[1].equals("false")) {
                throw new IOException("Invalid activity type in history.");
            }

            // Ignore repeated dates to preserve one completion per day.
            if (!loadedActivities.contains(date)) {
                loadedActivities.add(date);

                if (Boolean.parseBoolean(parts[1])) {
                    loadedWorkouts.add(date);
                }
            }
        }

        completedActivities.clear();
        completedWorkouts.clear();

        completedActivities.addAll(loadedActivities);
        completedWorkouts.addAll(loadedWorkouts);
    }
}
