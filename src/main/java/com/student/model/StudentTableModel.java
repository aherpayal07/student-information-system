package com.shadowfox.student.model;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class StudentTableModel extends AbstractTableModel {
    private final String[] columnNames = {"ID", "Name", "Age", "Gender", "Course", "Marks", "GPA"};
    private List<Student> students;

    public StudentTableModel(List<Student> students) {
        this.students = students;
    }

    @Override
    public int getRowCount() { return students.size(); }

    @Override
    public int getColumnCount() { return columnNames.length; }

    @Override
    public String getColumnName(int col) { return columnNames[col]; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Student s = students.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> s.getId();
            case 1 -> s.getName();
            case 2 -> s.getAge();
            case 3 -> s.getGender();
            case 4 -> s.getCourse();
            case 5 -> s.getMarks();
            case 6 -> s.getGpa();
            default -> null;
        };
    }
}