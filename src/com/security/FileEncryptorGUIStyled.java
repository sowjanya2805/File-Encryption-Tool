package com.security;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class FileEncryptorGUIStyled extends JFrame {

    private JTextField inputField;
    private JTextField outputField;
    private JPasswordField passwordField;
    private JComboBox<String> operationBox;
    private JButton actionButton;

    public FileEncryptorGUIStyled() {
        setTitle("File Encryptor / Decryptor");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Fullscreen
        setLayout(new BorderLayout());

        // Main panel with padding
        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(45, 45, 50)); // Dark background
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("SansSerif", Font.BOLD, 18);
        Font fieldFont = new Font("SansSerif", Font.PLAIN, 16);

        // Input file
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel inputLabel = new JLabel("Input File:");
        inputLabel.setForeground(Color.WHITE);
        inputLabel.setFont(labelFont);
        mainPanel.add(inputLabel, gbc);

        gbc.gridx = 1;
        inputField = new JTextField();
        inputField.setFont(fieldFont);
        mainPanel.add(inputField, gbc);

        gbc.gridx = 2;
        JButton browseInput = new JButton("Browse");
        browseInput.addActionListener(e -> chooseFile(inputField));
        mainPanel.add(browseInput, gbc);

        // Output file
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel outputLabel = new JLabel("Output File:");
        outputLabel.setForeground(Color.WHITE);
        outputLabel.setFont(labelFont);
        mainPanel.add(outputLabel, gbc);

        gbc.gridx = 1;
        outputField = new JTextField();
        outputField.setFont(fieldFont);
        mainPanel.add(outputField, gbc);

        gbc.gridx = 2;
        JButton browseOutput = new JButton("Browse");
        browseOutput.addActionListener(e -> chooseFile(outputField));
        mainPanel.add(browseOutput, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(labelFont);
        mainPanel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField();
        passwordField.setFont(fieldFont);
        mainPanel.add(passwordField, gbc);

        // Operation
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel operationLabel = new JLabel("Operation:");
        operationLabel.setForeground(Color.WHITE);
        operationLabel.setFont(labelFont);
        mainPanel.add(operationLabel, gbc);

        gbc.gridx = 1;
        operationBox = new JComboBox<>(new String[]{"Encrypt", "Decrypt"});
        operationBox.setFont(fieldFont);
        mainPanel.add(operationBox, gbc);

        // Action button
        gbc.gridx = 1;
        gbc.gridy = 4;
        actionButton = new JButton("Run");
        actionButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        actionButton.setBackground(new Color(70, 130, 180));
        actionButton.setForeground(Color.WHITE);
        actionButton.setFocusPainted(false);
        actionButton.addActionListener(this::performAction);
        mainPanel.add(actionButton, gbc);

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void chooseFile(JTextField field) {
        JFileChooser chooser = new JFileChooser();
        int option = chooser.showOpenDialog(this);
        if(option == JFileChooser.APPROVE_OPTION) {
            field.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void performAction(ActionEvent e) {
        String inputFile = inputField.getText();
        String outputFile = outputField.getText();
        String password = new String(passwordField.getPassword());
        String operation = operationBox.getSelectedItem().toString();

        if(inputFile.isEmpty() || outputFile.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            if(operation.equalsIgnoreCase("Encrypt")) {
                FileEncryptor.encrypt(inputFile, outputFile, password);
                JOptionPane.showMessageDialog(this, "File encrypted successfully!");
            } else {
                FileEncryptor.decrypt(inputFile, outputFile, password);
                JOptionPane.showMessageDialog(this, "File decrypted successfully!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FileEncryptorGUIStyled::new);
    }
}

