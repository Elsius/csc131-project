/*
 * AddHealthUI
 * Lets the user enter their name, height, weight and one exercise.
 * 11/28/2026
 * Authors: xalisha
 */
package ui;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import databasehandler.databaseHandler;
import exercise.Exercise;

public class AddHealthUI {
    public AddHealthUI(String username) {

        //Creating objects
        JFrame frame = new JFrame("Add Health Record");
        //Grid with 8 rows and 2 columns
        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));

        //Text fields for patient and exercise info
        JTextField nameField = new JTextField(15);
        JTextField heightField = new JTextField(15);
        JTextField weightField = new JTextField(15);
        JTextField exerciseField = new JTextField(15);
        JTextField repsField = new JTextField(15);
        JTextField durationField = new JTextField(15);
        JTextField exWeightField = new JTextField(15);

        //Buttons
        JButton saveButton = new JButton("Save");
        JButton backButton = new JButton("Back");

        //Panel Settings
        //Each label is added before its field so they line up in the grid
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Height (inches):"));
        panel.add(heightField);
        panel.add(new JLabel("Weight (lbs):"));
        panel.add(weightField);
        panel.add(new JLabel("Exercise Name:"));
        panel.add(exerciseField);
        panel.add(new JLabel("Reps:"));
        panel.add(repsField);
        panel.add(new JLabel("Duration (minutes):"));
        panel.add(durationField);
        panel.add(new JLabel("Weight Used (lbs):"));
        panel.add(exWeightField);
        panel.add(saveButton);
        panel.add(backButton);

        //Save button saves patient info and exercise to database
        saveButton.addActionListener(e -> {
            //If any number field has letters in it, the catch shows an error
            try {
                //Read the text boxes and convert the numbers
                String name = nameField.getText().trim();
                float height = Float.parseFloat(heightField.getText().trim());
                float weight = Float.parseFloat(weightField.getText().trim());
                String exerciseName = exerciseField.getText().trim();

                //Makes sure the name and exercise name aren't blank
                if (name.isEmpty() || exerciseName.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill in the name and exercise.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int reps = Integer.parseInt(repsField.getText().trim());
                double duration = Double.parseDouble(durationField.getText().trim());
                int exWeight = Integer.parseInt(exWeightField.getText().trim());

                // Today's date as YYYYMMDD
                int today = Integer.parseInt(
                        LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")));

                //Send patient info to the users table
                databaseHandler.savePatientInfo(username, name, height, weight);

                //Create the exercise and send to Exercise table
                Exercise exercise = new Exercise(exerciseName, duration, exWeight, today);
                exercise.setReps(reps);
                exercise.saveToDatabase(username);

                //Swap back to Dashboard
                JOptionPane.showMessageDialog(frame, "Health record saved!");
                frame.dispose();
                new DashboardUI(username);
            } catch (NumberFormatException ex) {
                //Runs when height, weight, reps, duration, or weight used is not a number
                JOptionPane.showMessageDialog(frame,
                        "Height, weight, reps, duration and weight used must be numbers.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        //Back button returns to dashboard without saving
        backButton.addActionListener(e -> {
            frame.dispose();
            new DashboardUI(username);
        });

        //Frame settings
        frame.add(panel);
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
