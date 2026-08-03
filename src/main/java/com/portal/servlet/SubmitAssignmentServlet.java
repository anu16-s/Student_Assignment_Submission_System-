package com.portal.servlet;

import com.portal.dao.UserDAO;
import com.portal.model.UserModels.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/SubmitAssignmentServlet")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
                 maxFileSize = 1024 * 1024 * 10,      // 10MB
                 maxRequestSize = 1024 * 1024 * 50)   // 50MB
public class SubmitAssignmentServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private static final String UPLOAD_DIR = "uploads";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Student student = (Student) session.getAttribute("user");
        if (student == null) { response.sendRedirect("index.jsp"); return; }

        int assignmentId = Integer.parseInt(request.getParameter("assignmentId"));
        Part filePart = request.getPart("file");
        String fileName = getFileName(filePart);
        
        // Basic server-side validation
        if (fileName == null || fileName.isEmpty()) {
            response.sendRedirect("student_dashboard.jsp?error=No file selected");
            return;
        }

        String applicationPath = request.getServletContext().getRealPath("");
        String uploadFilePath = applicationPath + File.separator + UPLOAD_DIR;
        
        File uploadDir = new File(uploadFilePath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        String savePath = uploadFilePath + File.separator + fileName;
        filePart.write(savePath);

        Submission sub = new Submission();
        sub.setAssignmentId(assignmentId);
        sub.setStudentId(student.getId());
        sub.setFilePath(UPLOAD_DIR + "/" + fileName);

        try {
           
        	if(userDAO.hasSubmitted(assignmentId, student.getId())){

        	    response.sendRedirect("student_dashboard.jsp?error=Assignment already submitted");
        	    return;
        	}

        	if(userDAO.isDeadlinePassed(assignmentId)){

        	    response.sendRedirect("student_dashboard.jsp?error=Deadline has been crossed");
        	    return;
        	}
        	System.out.println("Assignment ID = " + assignmentId);
        	System.out.println("Deadline Passed = " + userDAO.isDeadlinePassed(assignmentId));
        	userDAO.submitAssignment(sub);
            response.sendRedirect("student_dashboard.jsp?success=1");       } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("student_dashboard.jsp?error=Submission failed");
        }
    }

    private String getFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        String[] tokens = contentDisp.split(";");
        for (String token : tokens) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return "";
    }
}
