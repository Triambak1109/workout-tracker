# Workout tracker

A Java application that helps users stay consistent with their exercise routines by organizing weekly workouts and tracking progress.

## The Problem

Maintaining a consistent exercise routine can be difficult without a structured plan and a way to monitor progress. People may forget scheduled activities, struggle to maintain consistency, or lose motivation when they cannot easily track their progress. My Workout Tracker aims to address this problem by allowing users to organize their weekly exercise routines, receive daily reminders, and monitor their workout completion.
### MVP Scope
The Minimum Viable Product (MVP) will focus on these features:
* Personalized 7-day workout plan: Allows users to create a seven-day workout plan using their preferred activities.
* Workout streak tracking: Maintains a streak across consecutive days on which the scheduled activity is completed.
* Daily reminders: Provides reminders every day, including rest days, so users are aware of their scheduled activity or rest day.
* Weekly workout statistics: Displays the number of workouts completed per week.

## How it works 

Workout Tracker allows users to create a personalized 7-day workout schedule and view the activity planned for each day. The application provides daily reminders when launched, including reminders for rest days.
Users can mark scheduled activities as completed, maintain a streak across consecutive days of completed activities, and view the number of workouts completed each week. Users can also manually record their workout duration in minutes and view their total recorded workout duration for the week.
Workout schedules, completion history and workout durations are stored locally in CSV files, allowing users to retain their progress across application restarts.

![System Flowchart](docs/System-flowchart.png)

## Tech Stack

- **Language:** Java
- **Libraries:** LocalDate, ArrayList, HashMap, Scanner and Java NIO
- **External Tools:** IntelliJ IDEA, Git and GitHub
- **Data Storage:** Local CSV files using Java File I/O

## Setup 

### Requirements

- Java JDK 8 or later
- Git

No external libraries or dependencies will be required. 

### Steps:

All the following commands must be executed in Terminal (macOS/Linux) or Command Prompt/PowerShell (Windows).

1.Verify that Java and Git are installed using `java -version`, `javac -version` and `git --version` 

2.Clone the repository using:

git clone https://github.com/Triambak1109/workout-tracker.git

3.Navigate into the project director using:

cd workout-tracker

## Usage

After finishing all steps under setup you can now run the application:

1. Compile all the java source files using:

javac src/*.java

(If this does not work on windows use: javac src/Main.java src/WorkoutPlan.java src/WorkoutTracker.java)

2. Run the application:

java -cp src Main

Once launched, the user will be able to track workouts and get reminders to stay consistent.
The application uses a minimalistic interface that will  allow users to create plans and follow them easier.

### Example Input and Output

#### 1. Creating a Personalized Workout Plan

The user enters their preferred activity for each day of the week, including scheduled rest days.

![Workout Plan Creation](docs/plan-creation.png)

#### 2. Completing a Workout and Recording Duration

The application displays the daily reminder. The user selects option 4 to complete their scheduled workout and enters a duration of 72 minutes.

![Workout Completion](docs/workout-completion.png)

#### 3. Viewing Workout Progress

The user selects option 5 to display their current activity streak, number of workouts completed during the week, and total recorded workout duration.

![Workout Progress](docs/workout-progress.png)


## Roadmap

- [x] Implement personalized 7-day workout plans.
- [x] Implement workout streak tracking.
- [x] Implement daily reminders, including rest days.
- [x] Implement weekly workout statistics.
- [x] Test data persistence and error handling.
- [x] Implement workout duration tracker (a schedule feature).`

## Future scope

### The following features are planned for future development beyond the MVP:

- [x] Track the duration of each workout.
- [ ] Display the targeted muscle groups for every workout.
- [ ] Generate monthly summaries of completed and missed workouts.
- [ ] Allow users to modify existing workout plans.
- [ ] Send notifications to the user's device at a selected time.

## Demo

[Watch the Workout Tracker video walkthrough](https://youtu.be/q2TQ7ppv_Dk)

## Author

Triambak Srinivasan, https://github.com/Triambak1109


