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

Workout Tracker allows users to create a personalized 7-day workout schedule and view the activity planned for each day. Users can mark scheduled activities as completed, maintain a streak across consecutive days of completed activities, and view the number of workouts completed each week. The application also provides daily reminders, including on rest days, to help users stay consistent with their routine.

![System Flowchart](docs/System-flowchart.png)

## Tech Stack

Language: Java

Libraries: Java standard libraries, including LocalDate and ArrayList

External tools: IntelliJ IDEA, Git, and GitHub

Data Storage: Local CSV files using Java File I/O

## Setup 

Clone the repository:

git clone https://github.com/Triambak1109/workout-tracker.git

Navigate into the project directory:

cd workout-tracker

Open the project in IntelliJ IDEA.

Make sure a compatible Java JDK is installed.

Run Main.java to start the application.

## Usage

To start Workout Tracker, navigate to the project directory and run:

javac src/Main.java

java -cp src Main

Once launched, the user will be able to track workouts and get reminders to stay consistent.
The application uses a minimalistic interface that allows users to create plans and follow them easier.

## Roadmap

- [x] Implement personalized 7-day workout plans.
- [x] Implement workout streak tracking.
- [x] Implement daily reminders, including rest days.
- [x] Implement weekly workout statistics.
- [x] Test data persistence and error handling.
- [x] Implement at least one feature from Future Scope (chosen to implement a workout duration tracker).

## Future scope

### The following features are planned for future development beyond the MVP:

- [x] Track the duration of each workout.
- Display the targeted muscle groups for every workout.
- Generate monthly summaries of completed and missed workouts.
- Allow users to modify existing workout plans.
- Send notifications to the user's device at a selected time.

## The demo video


## Author

Triambak Srinivasan, https://github.com/Triambak1109


