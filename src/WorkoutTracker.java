
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class WorkoutTracker {

    private final ArrayList<LocalDate> completedActivities;
    private final ArrayList<LocalDate> completedWorkouts;
    private final HashMap<LocalDate, Integer> workoutDurations;

    public WorkoutTracker() {
        completedActivities = new ArrayList<>();
        completedWorkouts = new ArrayList<>();
        workoutDurations = new HashMap<>();
    }

    public boolean markCompleted(LocalDate date, String activity) {
        // Prevent the same day from being counted more than once.
        if (completedActivities.contains(date)) {
            return false;
        }
        completedActivities.add(date);

        // Rest days contribute to streaks but not workout totals.
        if (!activity.equalsIgnoreCase("Rest")) {
            completedWorkouts.add(date);
        }
        return true;
    }

    public boolean markCompleted(LocalDate date, String activity,
                                 int duration) {
        boolean restDay = activity.equalsIgnoreCase("Rest");

        if ((!restDay && duration <= 0)
                || (restDay && duration != 0)) {
            return false;
        }
        if (!markCompleted(date, activity)) {
            return false;
        }
        if (!restDay) {
            workoutDurations.put(date, duration);
        }
        return true;
    }

    public boolean isCompleted(LocalDate date) {
        return completedActivities.contains(date);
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

    public int getWorkoutDuration(LocalDate date) {
        return workoutDurations.getOrDefault(date, 0);
    }

    public long getWeeklyDuration(LocalDate today) {
        long total = 0;
        LocalDate startOfWeek = today.minusDays(
                today.getDayOfWeek().getValue() - 1);
        for (LocalDate date : completedWorkouts) {
            if (!date.isBefore(startOfWeek)
                    && !date.isAfter(today)) {

                total += getWorkoutDuration(date);
            }
        }
        return total;
    }

    public void displayProgress() {
        LocalDate today = LocalDate.now();

        System.out.println("\n--- Workout Progress ---");
        System.out.println("Current streak: "
                + getStreak(today) + " day(s)");
        System.out.println("Workouts completed this week: "
                + getWeeklyWorkouts(today));
        System.out.println("Total recorded workout duration this week: "
                + getWeeklyDuration(today) + " minutes");
        if (workoutDurations.containsKey(today)) {
            System.out.println("Today's workout duration: "
                    + getWorkoutDuration(today) + " minutes");
        }
    }

    public void saveHistory(Path file) throws IOException {
        ArrayList<String> lines = new ArrayList<>();

        for (LocalDate date : completedActivities) {
            boolean isWorkout = completedWorkouts.contains(date);

            // A blank duration preserves older workouts whose
            // duration was never recorded.
            String duration = "";

            if (workoutDurations.containsKey(date)) {
                duration = String.valueOf(
                        workoutDurations.get(date));
            } else if (!isWorkout) {
                duration = "0";
            }

            lines.add(date + "," + isWorkout + "," + duration);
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
        HashMap<LocalDate, Integer> loadedDurations = new HashMap<>();

        for (String line : lines) {
            String[] parts = line.split(",", -1);

            // Accepts both the original two-column format and the new three-column format.
            if (parts.length != 2 && parts.length != 3) {
                throw new IOException("Invalid workout history entry.");
            }
            LocalDate date;

            try {
                date = LocalDate.parse(parts[0]);
            } catch (DateTimeParseException e) {
                throw new IOException(
                        "Invalid date in workout history.", e);
            }

            if (!parts[1].equals("true")
                    && !parts[1].equals("false")) {
                throw new IOException(
                        "Invalid activity type in history.");
            }

            boolean isWorkout = Boolean.parseBoolean(parts[1]);
            int duration = 0;

            if (parts.length == 3 && !parts[2].isEmpty()) {
                try {
                    duration = Integer.parseInt(parts[2]);
                } catch (NumberFormatException e) {
                    throw new IOException(
                            "Invalid workout duration.", e);
                }
                if ((isWorkout && duration <= 0)
                        || (!isWorkout && duration != 0)) {
                    throw new IOException(
                            "Invalid workout duration in history.");
                }
            }

            // Ignore repeated dates to prevent duplicate completions.
            if (!loadedActivities.contains(date)) {
                loadedActivities.add(date);

                if (isWorkout) {
                    loadedWorkouts.add(date);

                    if (duration > 0) {
                        loadedDurations.put(date, duration);
                    }
                }
            }
        }
        // Replace existing data only after successful validation.
        completedActivities.clear();
        completedWorkouts.clear();
        workoutDurations.clear();

        completedActivities.addAll(loadedActivities);
        completedWorkouts.addAll(loadedWorkouts);
        workoutDurations.putAll(loadedDurations);
    }
}
