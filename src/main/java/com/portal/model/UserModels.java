package com.portal.model;

import java.time.LocalDateTime;

public class UserModels {
    public static class Student {
        private int id;
        private String name;
        private String classroom;
        private String rollNumber;
        private String email;
        private String password;
        

        // Getters and Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getClassroom() { return classroom; }
        public void setClassroom(String classroom) { this.classroom = classroom; }
        public String getRollNumber() { return rollNumber; }
        public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class Teacher {
        private int id;
        private String name;
        private String email;
        private String subject;
        private String password;

        // Getters and Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getSubject() { return subject; }
        public void setSubject(String subject) { this.subject = subject; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

   
    	public static class Assignment {

    	    private int id;
    	    private int teacherId;
    	    private String title;
    	    private String description;
    	    private String dueDate;
    	    private String allowedFormats;
    	    private String teacherName;
    	    private String status;
    	    private boolean deadlinePassed;
    	    private String subject;

    	    public String getSubject() {
    	        return subject;
    	    }

    	    public void setSubject(String subject) {
    	        this.subject = subject;
    	    }
    	    public int getId() {
    	        return id;
    	    }

    	    public void setId(int id) {
    	        this.id = id;
    	    }

    	    public int getTeacherId() {
    	        return teacherId;
    	    }

    	    public void setTeacherId(int teacherId) {
    	        this.teacherId = teacherId;
    	    }

    	    public String getTitle() {
    	        return title;
    	    }

    	    public void setTitle(String title) {
    	        this.title = title;
    	    }

    	    public String getDescription() {
    	        return description;
    	    }

    	    public void setDescription(String description) {
    	        this.description = description;
    	    }

    	    public String getDueDate() {
    	        return dueDate;
    	    }

    	    public void setDueDate(String dueDate) {
    	        this.dueDate = dueDate;
    	    }

    	    public String getAllowedFormats() {
    	        return allowedFormats;
    	    }

    	    public void setAllowedFormats(String allowedFormats) {
    	        this.allowedFormats = allowedFormats;
    	    }

    	    public String getTeacherName() {
    	        return teacherName;
    	    }

    	    public void setTeacherName(String teacherName) {
    	        this.teacherName = teacherName;
    	    }

    	    public String getStatus() {
    	        return status;
    	    }

    	    public void setStatus(String status) {
    	        this.status = status;
    	    }

    	    public boolean isDeadlinePassed() {
    	        return deadlinePassed;
    	    }

    	    public void setDeadlinePassed(boolean deadlinePassed) {
    	        this.deadlinePassed = deadlinePassed;
    	    }
    	}
    

    public static class Submission {
        private int id;
        private int assignmentId;
        private int studentId;
        private String filePath;
        private String submissionDate;
        private String status;
        private String grade;
        private String feedback;
        private String studentName; // For UI display
        private String assignmentTitle; // For UI display

        // Getters and Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public int getAssignmentId() { return assignmentId; }
        public void setAssignmentId(int assignmentId) { this.assignmentId = assignmentId; }
        public int getStudentId() { return studentId; }
        public void setStudentId(int studentId) { this.studentId = studentId; }
        public String getFilePath() { return filePath; }
        public void setFilePath(String filePath) { this.filePath = filePath; }
        public String getSubmissionDate() { return submissionDate; }
        public void setSubmissionDate(String submissionDate) { this.submissionDate = submissionDate; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getGrade() { return grade; }
        public void setGrade(String grade) { this.grade = grade; }
        public String getFeedback() { return feedback; }
        public void setFeedback(String feedback) { this.feedback = feedback; }
        public String getStudentName() { return studentName; }
        public void setStudentName(String studentName) { this.studentName = studentName; }
        public String getAssignmentTitle() { return assignmentTitle; }
        public void setAssignmentTitle(String assignmentTitle) { this.assignmentTitle = assignmentTitle; }
    }
    
}
