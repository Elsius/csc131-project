package ui;

import databasehandler.databaseHandler;

import javax.swing.*;
import java.awt.*;

public class AddPatientInfoUI {
    public AddPatientInfoUI(String username) {
        //Creating objects
        JFrame frame = new JFrame("Add Patient Info");

        //Grid with 4 rows and 2 columns
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 15));

        //Text fields for patient info
        JTextField nameField = new JTextField(10);
        JTextField heightField = new JTextField(10);
        JTextField weightField = new JTextField(10);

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
        panel.add(saveButton);
        panel.add(backButton);

        //Save button saves patient info to database
        saveButton.addActionListener(e -> {
            //If any number field has letters in it, the catch shows an error
            try {
                //Read the text boxes and convert the numbers
                String name = nameField.getText().trim();

                //Makes sure the name isn't blank
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill in the name.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                float height = Float.parseFloat(heightField.getText().trim());
                float weight = Float.parseFloat(weightField.getText().trim());

                //Send patient info to the users table
                databaseHandler.savePatientInfo(username, name, height, weight);
                
                //Swap back to Dashboard
                JOptionPane.showMessageDialog(frame, "Patient info saved!");
                frame.dispose();
                new DashboardUI(username);

            } catch (NumberFormatException ex) {
                //Runs when height or weight is not a number
                JOptionPane.showMessageDialog(frame,
                        "Height and weight must be numbers.", "Error", JOptionPane.ERROR_MESSAGE);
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
