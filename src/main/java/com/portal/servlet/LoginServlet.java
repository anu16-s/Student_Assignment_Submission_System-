package com.portal.servlet;

import com.portal.dao.UserDAO;
import com.portal.model.UserModels.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String role = request.getParameter("role");
        String name = request.getParameter("name");
        String password = request.getParameter("password");
        HttpSession session = request.getSession();

        try {
            if ("student".equals(role)) {
                Student student = userDAO.loginStudent(name, password);
                if (student != null) {
                    session.setAttribute("user", student);
                    session.setAttribute("role", "student");
                    List<Assignment> assignments =  userDAO.getAllAssignments(student.getId());
                    request.setAttribute("assignments", assignments);
                    request.getRequestDispatcher("student_dashboard.jsp").forward(request, response);
                } else {
                    response.sendRedirect("index.jsp?error=Invalid credentials");
                }
            } else {
                Teacher teacher = userDAO.loginTeacher(name, password);
                if (teacher != null) {
                    session.setAttribute("user", teacher);
                    session.setAttribute("role", "teacher");
                    List<Submission> submissions = userDAO.getSubmissionsByTeacher(teacher.getId());
                    request.setAttribute("submissions", submissions);
                    request.getRequestDispatcher("teacher_dashboard.jsp").forward(request, response);
                } else {
                    response.sendRedirect("index.jsp?error=Invalid credentials");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("index.jsp?error=Database error");
        }
    }
}
