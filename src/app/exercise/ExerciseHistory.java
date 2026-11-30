/*
 * ExerciseHistory
 * Holds a list of exercises for a particular date for the front end to
 * display to the user.
 * Last updated: 11/30/2026
 * Authors: Elsius, kcompsci9, xalisha
 * 11/15/2026 update: getHistory function implementation.
 * Fetches and processes into "exercises" list
 * 11/26/2026 update: switched ExerciseListID to username, implemented
 * sortByName, removed year and month
 */

package exercise;

import databasehandler.databaseHandler;
import java.sql.*;
import java.util.*;

public class ExerciseHistory {
    private List<Exercise> exercises = new ArrayList<>(); // a list of exercises

	/**
	 * Sorts the exercise date of each item.
	 */
    public void sortByDate() {
		this.exercises.sort((a, b) -> Integer.compare(a.getDate(), b.getDate()));
    }

	/**
	 * Sorts the exercise list by the name of each item.
	 */
    public void sortByName() {
		this.exercises.sort((a, b) -> a.getExerciseName()
							.compareToIgnoreCase(b.getExerciseName()));
    }

	/**
	 * Gets the exercise history.
	 * @return A List of Exercises.
	 */
    public List<Exercise> getHistory(){
		return this.exercises;
    }
    // 
    // maybe determine ExerciseListID from year/month/user id?
	/**
	 * Pulls info from the backend to populate the Exercise list.
	 */
    public void updateHistory(String username) {
        // Attempt to connect to database and prepare SQL.
        String query = "SELECT ID, name, reps, duration, weight, date "
			+ "FROM Exercise "
			+ "WHERE Username = ? ORDER BY date DESC, ID DESC";
        try (
                Connection databaseConnection = databaseHandler.connect();
                PreparedStatement preparedStatement
			= databaseConnection.prepareStatement(query);) {
            preparedStatement.setString(1, username);

            // Attempt to query the database.
            try (ResultSet result = preparedStatement.executeQuery()) {
                // If the query is successful, then update the exercise list.
                exercises = new ArrayList<>();

                // loops through results, constructs an Exercise object, adds to
				// "exercises" list
                while (result.next()) {
                    String resultName = result.getString("Name");
                    double resultDuration = result.getDouble("Duration");
                    int resultWeight = result.getInt("Weight");
                    int resultDate = result.getInt("Date");
                    Exercise newEntry = new Exercise(resultName,
													 resultDuration,
													 resultWeight,
													 resultDate);
                    newEntry.setReps(result.getInt("Reps"));
                    exercises.add(newEntry);
                }
            }
        } catch (SQLException e) {
            System.err.println("Failed to communicate with database");
            e.printStackTrace();
        }
    }
}
