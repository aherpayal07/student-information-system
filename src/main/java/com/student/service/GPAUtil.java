package com.shadowfox.student.service;

public class GPAUtil {
    public static double calculateGPA(double marks) {
        if (marks >= 90) return 10.0;
        if (marks >= 80) return 9.0;
        if (marks >= 70) return 8.0;
        if (marks >= 60) return 7.0;
        if (marks >= 50) return 6.0;
        if (marks >= 40) return 5.0;
        return 0.0; // Fail
    }

    public static String getStatus(double marks) {
        return marks >= 40 ? "Pass" : "Fail";
    }
}