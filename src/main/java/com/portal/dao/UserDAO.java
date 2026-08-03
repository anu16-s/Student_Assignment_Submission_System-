package com.portal.dao;

import com.portal.model.UserModels.*;
import com.portal.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    
    // --- Student Operations ---
    public boolean registerStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (name, classroom, roll_number, email, password) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getClassroom());
            pstmt.setString(3, student.getRollNumber());
            pstmt.setString(4, student.getEmail());
            pstmt.setString(5, student.getPassword());
            return pstmt.executeUpdate() > 0;
        }
    }

    public Student loginStudent(String name, String password) throws SQLException {
        String sql = "SELECT * FROM students WHERE name = ? AND password = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student();
                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setClassroom(rs.getString("classroom"));
                    s.setRollNumber(rs.getString("roll_number"));
                    s.setEmail(rs.getString("email"));
                    return s;
                }
            }
        }
        return null;
    }

    // --- Teacher Operations ---
    public boolean registerTeacher(Teacher teacher) throws SQLException {
        String sql = "INSERT INTO teachers (name, email, subject, password) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, teacher.getName());
            pstmt.setString(2, teacher.getEmail());
            pstmt.setString(3, teacher.getSubject());
            pstmt.setString(4, teacher.getPassword());
            return pstmt.executeUpdate() > 0;
        }
    }

    public Teacher loginTeacher(String name, String password) throws SQLException {
        String sql = "SELECT * FROM teachers WHERE name = ? AND password = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Teacher t = new Teacher();
                    t.setId(rs.getInt("id"));
                    t.setName(rs.getString("name"));
                    t.setEmail(rs.getString("email"));
                    t.setSubject(rs.getString("subject"));
                    return t;
                }
            }
        }
        return null;
    }

    // --- Assignment Operations ---
    public boolean createAssignment(Assignment assignment) throws SQLException {
        String sql = "INSERT INTO assignments (teacher_id, title, description, due_date, allowed_formats) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, assignment.getTeacherId());
            pstmt.setString(2, assignment.getTitle());
            pstmt.setString(3, assignment.getDescription());
            pstmt.setString(4, assignment.getDueDate());
            pstmt.setString(5, assignment.getAllowedFormats());
            return pstmt.executeUpdate() > 0;
        }
    }

    public List<Assignment> getAllAssignments(int studentId) throws SQLException {

        List<Assignment> list = new ArrayList<>();

        String sql =
        	    "SELECT a.*, t.name AS teacher_name, t.subject AS subject, " +
        	    "COALESCE(s.status,'Pending') AS status "  +
            "FROM assignments a " +
            "JOIN teachers t ON a.teacher_id = t.id " +
            "LEFT JOIN submissions s " +
            "ON a.id = s.assignment_id AND s.student_id = ? " +
            "ORDER BY a.due_date ASC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Assignment a = new Assignment();

                a.setId(rs.getInt("id"));
                a.setTeacherId(rs.getInt("teacher_id"));
                a.setTitle(rs.getString("title"));
                a.setDescription(rs.getString("description"));
                a.setDueDate(rs.getString("due_date"));
                a.setAllowedFormats(rs.getString("allowed_formats"));
                a.setTeacherName(rs.getString("teacher_name"));
                a.setSubject(rs.getString("subject"));

                // NEW
                a.setStatus(rs.getString("status"));

                list.add(a);
            }
        }

        return list;
    }

    // --- Submission Operations ---
    public boolean submitAssignment(Submission sub) throws SQLException {
        String sql = "INSERT INTO submissions (assignment_id, student_id, file_path) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, sub.getAssignmentId());
            pstmt.setInt(2, sub.getStudentId());
            pstmt.setString(3, sub.getFilePath());
            return pstmt.executeUpdate() > 0;
        }
    }

    public List<Submission> getSubmissionsByStudent(int studentId) throws SQLException {
        List<Submission> list = new ArrayList<>();
        String sql = "SELECT s.*, a.title as assignment_title FROM submissions s JOIN assignments a ON s.assignment_id = a.id WHERE s.student_id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Submission s = new Submission();
                    s.setId(rs.getInt("id"));
                    s.setAssignmentId(rs.getInt("assignment_id"));
                    s.setFilePath(rs.getString("file_path"));
                    s.setSubmissionDate(rs.getString("submission_date"));
                    s.setStatus(rs.getString("status"));
                    s.setGrade(rs.getString("grade"));
                    s.setFeedback(rs.getString("feedback"));
                    s.setAssignmentTitle(rs.getString("assignment_title"));
                    list.add(s);
                }
            }
        }
        return list;
    }
    public boolean isDeadlinePassed(int assignmentId) throws SQLException {

        String sql = "SELECT due_date FROM assignments WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, assignmentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Timestamp dueDate = rs.getTimestamp("due_date");

                Timestamp current = new Timestamp(System.currentTimeMillis());

                return current.after(dueDate);
            }
        }

        return false;
    }
    public boolean hasSubmitted(int assignmentId, int studentId) throws SQLException {

        String sql = "SELECT COUNT(*) FROM submissions WHERE assignment_id = ? AND student_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, assignmentId);
            pstmt.setInt(2, studentId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        }

        return false;
    }

    public List<Submission> getSubmissionsByTeacher(int teacherId) throws SQLException {
        List<Submission> list = new ArrayList<>();
        String sql = "SELECT s.*, a.title as assignment_title, st.name as student_name FROM submissions s " +
                     "JOIN assignments a ON s.assignment_id = a.id " +
                     "JOIN students st ON s.student_id = st.id " +
                     "WHERE a.teacher_id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, teacherId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Submission s = new Submission();
                    s.setId(rs.getInt("id"));
                    s.setAssignmentTitle(rs.getString("assignment_title"));
                    s.setStudentName(rs.getString("student_name"));
                    s.setFilePath(rs.getString("file_path"));
                    s.setSubmissionDate(rs.getString("submission_date"));
                    s.setStatus(rs.getString("status"));
                    s.setGrade(rs.getString("grade"));
                    list.add(s);
                }
            }
        }
        return list;
    }
}
