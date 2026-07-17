package com.shadowfox.student;

import com.shadowfox.student.controller.StudentController;
import com.shadowfox.student.service.StudentService;
import com.shadowfox.student.view.StudentView;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            // Set System Look and Feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            StudentView view = new StudentView();
            StudentService service = new StudentService();
            new StudentController(view, service);
            view.setVisible(true);
        });
    }
}