# Movie Backlog Tracker

## About

Movie Backlog Tracker is a Kotlin console application that allows users to organise and manage a personal movie collection and its associated actors.

The application provides functionality for managing movies, tracking viewing progress, managing actor relationships and generating statistical reports.

This project was developed as part of the Software Development Tools module at SETU.

## Features

- Add, view, update and delete movies.
- Add, view, update and delete actors.
- Associate actors with movies and remove actors from movies.
- Maintain unique IDs for movies and actors.
- Track movie viewing status (Watched / To Watch).
- Search for movies by title and release year.
- Search for actors by name and date of birth.
- Filter movies by genre and viewing status.
- Generate statistical reports for movies, actors and movie-actor relationships.
- Validate user input and prevent invalid or duplicate entries.
- Save and load application data using JSON persistence.

## Technologies Used

- Kotlin
- Gradle
- JUnit 5
- JaCoCo – Test coverage reporting
- Detekt – Static code analysis
- Jackson – JSON serialisation and deserialisation
- Git and GitHub
- GitHub Actions – Automated build, testing and code-quality checks

## Project Structure

The project follows a **Layered Architecture**, with responsibilities separated into distinct packages:

- **Model:** Contains the Movie, Actor and MovieActor data classes.
- **Service:** Handles application functionality, business logic and data management.
- **Persistence:** Handles saving and loading application data using JSON.
- **Utils:** Contains supporting functionality, including user input handling.
- **Main:** Contains the console menu and manages user interaction.
- **Test:** Contains JUnit 5 tests for the application's models and services.

## Testing

JUnit 5 is used to test the application's functionality and business logic.

Testing covers:

- Movie, actor and relationship management.
- Create, read, update and delete operations.
- Searching, filtering and input validation.
- Report generation and statistical calculations.
- JSON persistence and data handling.
- Model behaviour.

JaCoCo is used to measure code coverage, while Detekt performs static code analysis to help maintain code quality.

## GitHub Actions

GitHub Actions automates important project checks, including:

- Gradle build and test execution.
- JaCoCo test coverage reporting.
- Detekt static code analysis.

