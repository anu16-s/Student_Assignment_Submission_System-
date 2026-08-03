package com.portal.servlet;

import com.portal.dao.UserDAO;
import com.portal.model.UserModels.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String role = request.getParameter("role");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            if ("student".equals(role)) {
                Student s = new Student();
                s.setName(name);
                s.setClassroom(request.getParameter("classroom"));
                s.setRollNumber(request.getParameter("rollNumber"));
                s.setEmail(email);
                s.setPassword(password);
                userDAO.registerStudent(s);
            } else {
                Teacher t = new Teacher();
                t.setName(name);
                t.setEmail(email);
                t.setSubject(request.getParameter("subject"));
                t.setPassword(password);
                userDAO.registerTeacher(t);
            }
            response.sendRedirect("index.jsp?msg=Registration successful");
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("index.jsp?error=Registration failed");
        }
    }
}
