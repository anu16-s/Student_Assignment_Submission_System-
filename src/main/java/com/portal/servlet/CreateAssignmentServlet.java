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

@WebServlet("/CreateAssignmentServlet")
public class CreateAssignmentServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
        if (teacher == null) { response.sendRedirect("index.jsp"); return; }

        Assignment a = new Assignment();
        a.setTeacherId(teacher.getId());
        a.setTitle(request.getParameter("title"));
        a.setDescription(request.getParameter("description"));
        a.setDueDate(request.getParameter("dueDate"));
        a.setAllowedFormats(request.getParameter("formats"));

        try {
        	userDAO.createAssignment(a);

        	response.sendRedirect("teacher_dashboard.jsp");
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("teacher_dashboard.jsp?error=Failed to create");
        }
    }
}
