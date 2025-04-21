# Sentio
## Unlock your potential

Sentio is a JavaFX-based application designed to help users track and visualize their emotional well-being over time. The application provides an intuitive interface for logging daily emotions, viewing trends, and analyzing patterns in your emotional state.

## Features

- **Emotion Logging**: Record your daily emotions with timestamps and descriptive entries
- **Visual Analytics**: View your emotional trends through interactive charts
- **Wellness Tracking**: Monitor your emotional well-being over time
- **Data Persistence**: Save your emotion logs to CSV files for future reference
- **Modern UI**: Clean, intuitive interface with a calming color scheme

## Getting Started

### Prerequisites

- Java 17 or higher
- JavaFX 17 or higher
- Maven (for building the project)

## Usage

### Main Dashboard

The main dashboard provides an overview of your emotional state over the past 10 days. The chart displays your mood scores, allowing you to quickly identify trends and patterns.

### Logging Emotions

1. Click on the "Log" button in the navigation menu
2. Enter the date and time of your emotion
3. Write a description of how you're feeling
4. Rate your mood on a scale of 1-10
5. Click "Submit" to save your entry

### Viewing Wellness Data

The wellness view provides a more detailed analysis of your emotional well-being:
- View your mood scores over time
- Analyze patterns in your emotional state
- Track your emotional journey

### Data Management

- **Saving Data**: Your emotion logs are automatically saved to a CSV file
- **Loading Data**: Use the file menu to load previously saved logs
- **Exporting Data**: Export your logs for backup or analysis in other applications

## Running the Application
Navigate to target/classes. To run the application, use the following command in your terminal:

```bash
java --module-path "/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml app.GUI
```

or, to run the jar file

```bash
java --module-path "/path/to/javafx-sdk/lib" --add-modules
javafx.controls,javafx.fxml -jar sentio.jar
```


## Requirements
- JavaFX

## Acknowledgments

- JavaFX for the UI framework
- DJL (Deep Java Library) for AI capabilities
- JavaFX Docs for Chart documentation

### Your dope authors
Rumeza Fatima, Subomi Ibitowa, Favour Iheanyichukwu

