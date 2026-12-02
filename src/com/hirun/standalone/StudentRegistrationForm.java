
package com.hirun.standalone;

import javax.swing.*;
import java.awt.*;

public class StudentRegistrationForm {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Main Window
            JFrame frame = new JFrame("Student Registration");

            frame.setSize(500, 400);

            frame.setDefaultCloseOperation(
                    JFrame.EXIT_ON_CLOSE
            );

            frame.setLocationRelativeTo(null);

            // Main Panel
            JPanel panel = new JPanel();

            panel.setLayout(new GridLayout(5, 2, 10, 15));

            panel.setBorder(
                    BorderFactory.createEmptyBorder(30, 30, 30, 30)
            );

            // Components
            JLabel lblName = new JLabel("Student Name:");

            JTextField txtName = new JTextField();

            JLabel lblEmail = new JLabel("Email:");

            JTextField txtEmail = new JTextField();

            JLabel lblAge = new JLabel("Age:");

            JTextField txtAge = new JTextField();

            JLabel lblAddress = new JLabel("Address:");

            JTextField txtAddress = new JTextField();

            JButton btnSave = new JButton("Save");

            JButton btnReset = new JButton("Reset");

            // Add Components
            panel.add(lblName);
            panel.add(txtName);

            panel.add(lblEmail);
            panel.add(txtEmail);

            panel.add(lblAge);
            panel.add(txtAge);

            panel.add(lblAddress);
            panel.add(txtAddress);

            panel.add(btnSave);
            panel.add(btnReset);

            // Save Button
            btnSave.addActionListener(e -> {

                String name = txtName.getText();

                String email = txtEmail.getText();

                String age = txtAge.getText();

                String address = txtAddress.getText();

                JOptionPane.showMessageDialog(
                        frame,
                        "Student Name: " + name +
                                "\nEmail: " + email +
                                "\nAge: " + age +
                                "\nAddress: " + address
                );

            });

            // Reset Button
            btnReset.addActionListener(e -> {

                txtName.setText("");
                txtEmail.setText("");
                txtAge.setText("");
                txtAddress.setText("");

            });

            // Add Panel to Frame
            frame.add(panel);

            // Show Window
            frame.setVisible(true);

        });
    }
}
