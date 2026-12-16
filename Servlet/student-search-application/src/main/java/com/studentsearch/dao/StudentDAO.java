package com.studentsearch.dao;

import com.studentsearch.model.Student;
import com.studentsearch.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public List<Student> getStudents(String keyword) throws SQLException {

        List<Student> students = new ArrayList<>();

        boolean searching = keyword != null && !keyword.trim().isEmpty();

        String sql;

        if (searching) {
            sql = "SELECT * FROM Student "
                + "WHERE full_name LIKE ? ESCAPE '!' "
                + "OR course LIKE ? ESCAPE '!' "
                + "ORDER BY student_id DESC";
        } else {
            sql = "SELECT * FROM Student ORDER BY student_id DESC";
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (searching) {

                // Escape SQL LIKE special characters
                String escapedKeyword = keyword.trim()
                        .replace("!", "!!")
                        .replace("%", "!%")
                        .replace("_", "!_");

                String searchPattern = "%" + escapedKeyword + "%";

                ps.setString(1, searchPattern);
                ps.setString(2, searchPattern);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Student student = new Student();

                    student.setStudentId(rs.getInt("student_id"));
                    student.setFullName(rs.getString("full_name"));
                    student.setEmail(rs.getString("email"));
                    student.setAge(rs.getInt("age"));
                    student.setCourse(rs.getString("course"));

                    students.add(student);
                }
            }
        }

        return students;
    }
}