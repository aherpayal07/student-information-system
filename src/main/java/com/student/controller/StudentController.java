package com.shadowfox.student.controller;

import com.shadowfox.student.model.Student;
import com.shadowfox.student.model.StudentTableModel;
import com.shadowfox.student.service.GPAUtil;
import com.shadowfox.student.service.StudentService;
import com.shadowfox.student.view.StudentView;

import javax.swing.*;
import java.util.Optional;

public class StudentController {
    private StudentView view;
    private StudentService service;

    public StudentController(StudentView view, StudentService service) {
        this.view = view;
        this.service = service;
        initController();
    }

    private void initController() {
        view.btnAdd.addActionListener(e -> addStudent());
        view.btnUpdate.addActionListener(e -> updateStudent());
        view.btnDelete.addActionListener(e -> deleteStudent());
        view.btnSearch.addActionListener(e -> searchStudent());
        view.btnClear.addActionListener(e -> clearForm());
        view.btnExit.addActionListener(e -> System.exit(0));
        
        view.studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && view.studentTable.getSelectedRow() != -1) {
                fillFormFromTable();
            }
        });

        refreshTable();
    }

    private void addStudent() {
        try {
            validateInputs();
            String id = view.txtId.getText();
            if (service.findById(id).isPresent()) {
                JOptionPane.showMessageDialog(view, "ID already exists!");
                return;
            }
            
            Student s = getStudentFromForm();
            service.addStudent(s);
            refreshTable();
            clearForm();
            JOptionPane.showMessageDialog(view, "Student Added Successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
        }
    }

    private void updateStudent() {
        try {
            validateInputs();
            Student s = getStudentFromForm();
            service.updateStudent(s);
            refreshTable();
            JOptionPane.showMessageDialog(view, "Student Updated Successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
        }
    }

    private void deleteStudent() {
        String id = view.txtId.getText();
        if (id.isEmpty()) return;

        int confirm = JOptionPane.showConfirmDialog(view, "Delete this student?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (service.deleteStudent(id)) {
                refreshTable();
                clearForm();
                JOptionPane.showMessageDialog(view, "Deleted Successfully!");
            }
        }
    }

    private void searchStudent() {
        String id = view.txtId.getText();
        Optional<Student> s = service.findById(id);
        if (s.isPresent()) {
            Student student = s.get();
            view.txtName.setText(student.getName());
            view.txtAge.setText(String.valueOf(student.getAge()));
            view.comboGender.setSelectedItem(student.getGender());
            view.txtCourse.setText(student.getCourse());
            view.txtMarks.setText(String.valueOf(student.getMarks()));
            view.lblGPAValue.setText(String.valueOf(student.getGpa()));
        } else {
            JOptionPane.showMessageDialog(view, "Student Not Found!");
        }
    }

    private void validateInputs() throws Exception {
        if (!view.txtId.getText().matches("\\d+")) throw new Exception("ID must be numeric!");
        if (view.txtName.getText().isEmpty()) throw new Exception("Name cannot be empty!");
        int age = Integer.parseInt(view.txtAge.getText());
        if (age < 15 || age > 40) throw new Exception("Age must be between 15 and 40!");
        double marks = Double.parseDouble(view.txtMarks.getText());
        if (marks < 0 || marks > 100) throw new Exception("Marks must be 0-100!");
    }

    private Student getStudentFromForm() {
        String id = view.txtId.getText();
        String name = view.txtName.getText();
        int age = Integer.parseInt(view.txtAge.getText());
        String gender = (String) view.comboGender.getSelectedItem();
        String course = view.txtCourse.getText();
        double marks = Double.parseDouble(view.txtMarks.getText());
        double gpa = GPAUtil.calculateGPA(marks);
        return new Student(id, name, age, gender, course, marks, gpa);
    }

    private void fillFormFromTable() {
        int row = view.studentTable.getSelectedRow();
        view.txtId.setText(view.studentTable.getValueAt(row, 0).toString());
        view.txtName.setText(view.studentTable.getValueAt(row, 1).toString());
        view.txtAge.setText(view.studentTable.getValueAt(row, 2).toString());
        view.comboGender.setSelectedItem(view.studentTable.getValueAt(row, 3).toString());
        view.txtCourse.setText(view.studentTable.getValueAt(row, 4).toString());
        view.txtMarks.setText(view.studentTable.getValueAt(row, 5).toString());
        view.lblGPAValue.setText(view.studentTable.getValueAt(row, 6).toString());
    }

    private void clearForm() {
        view.txtId.setText("");
        view.txtName.setText("");
        view.txtAge.setText("");
        view.txtCourse.setText("");
        view.txtMarks.setText("");
        view.lblGPAValue.setText("0.0");
    }

    private void refreshTable() {
        view.studentTable.setModel(new StudentTableModel(service.getAllStudents()));
    }
}