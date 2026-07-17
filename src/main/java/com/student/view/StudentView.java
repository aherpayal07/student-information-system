package com.shadowfox.student.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StudentView extends JFrame {
    // Fields
    public JTextField txtId = new JTextField(15);
    public JTextField txtName = new JTextField(15);
    public JTextField txtAge = new JTextField(15);
    public JComboBox<String> comboGender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
    public JTextField txtCourse = new JTextField(15);
    public JTextField txtMarks = new JTextField(15);
    public JLabel lblGPAValue = new JLabel("0.0");

    // Buttons
    public JButton btnAdd = new JButton("Add");
    public JButton btnUpdate = new JButton("Update");
    public JButton btnDelete = new JButton("Delete");
    public JButton btnSearch = new JButton("Search");
    public JButton btnClear = new JButton("Clear");
    public JButton btnExit = new JButton("Exit");
    public JButton btnExport = new JButton("Export PDF");

    // Table
    public JTable studentTable = new JTable();
    private JScrollPane scrollPane = new JScrollPane(studentTable);

    public StudentView() {
        setTitle("Student Information System - ShadowFox");
        setSize(1000, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Styling
        Font mainFont = new Font("Segoe UI", Font.PLAIN, 14);
        Color primaryColor = new Color(51, 153, 255);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        inputPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addComponent(inputPanel, new JLabel("Student ID:"), gbc, 0, 0);
        addComponent(inputPanel, txtId, gbc, 1, 0);
        addComponent(inputPanel, new JLabel("Name:"), gbc, 0, 1);
        addComponent(inputPanel, txtName, gbc, 1, 1);
        addComponent(inputPanel, new JLabel("Age:"), gbc, 0, 2);
        addComponent(inputPanel, txtAge, gbc, 1, 2);
        addComponent(inputPanel, new JLabel("Gender:"), gbc, 0, 3);
        addComponent(inputPanel, comboGender, gbc, 1, 3);
        addComponent(inputPanel, new JLabel("Course:"), gbc, 0, 4);
        addComponent(inputPanel, txtCourse, gbc, 1, 4);
        addComponent(inputPanel, new JLabel("Marks:"), gbc, 0, 5);
        addComponent(inputPanel, txtMarks, gbc, 1, 5);
        addComponent(inputPanel, new JLabel("Calculated GPA:"), gbc, 0, 6);
        lblGPAValue.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblGPAValue.setForeground(primaryColor);
        addComponent(inputPanel, lblGPAValue, gbc, 1, 6);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(7, 1, 5, 5));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnExport);
        buttonPanel.add(btnExit);

        // Right side container
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(inputPanel, BorderLayout.CENTER);
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add to Frame
        add(rightPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        // Table Styling
        studentTable.setRowHeight(25);
        studentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
    }

    private void addComponent(JPanel panel, Component comp, GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;
        panel.add(comp, gbc);
    }
}