package com.shadowfox.student.service;

import com.shadowfox.student.model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentService {
    private List<Student> studentList = new ArrayList<>();

    public void addStudent(Student student) {
        studentList.add(student);
    }

    public List<Student> getAllStudents() {
        return studentList;
    }

    public boolean deleteStudent(String id) {
        return studentList.removeIf(s -> s.getId().equals(id));
    }

    public Optional<Student> findById(String id) {
        return studentList.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public void updateStudent(Student updatedStudent) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId().equals(updatedStudent.getId())) {
                studentList.set(i, updatedStudent);
                break;
            }
        }
    }
}