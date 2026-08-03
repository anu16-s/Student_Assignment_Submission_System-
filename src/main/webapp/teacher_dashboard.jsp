<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.portal.model.UserModels.*" %>
<%@ page import="java.util.List" %>
<%
    Teacher teacher = (Teacher) session.getAttribute("user");
    if (teacher == null) { response.sendRedirect("index.jsp"); return; }
    List<Submission> submissions = (List<Submission>) request.getAttribute("submissions");
    String initials = teacher.getName().substring(0, 1).toUpperCase();
%>
<!DOCTYPE html>
<html>
<head>
    <title>Teacher Dashboard | Scholar's Portal</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <nav class="dashboard-nav">
        <h2 class="serif" style="color: var(--ink-blue);">Scholar's Portal</h2>
        <div class="user-profile">
            <div class="avatar"><%= initials %></div>
            <div class="dropdown-menu">
                <p><strong><%= teacher.getName() %></strong></p>
                <p style="color: var(--pencil-gray); font-size: 0.9rem;"><%= teacher.getSubject() %></p>
                <hr style="margin: 0.5rem 0; border: 0; border-top: 1px solid var(--paper-line);">
                <a href="LogoutServlet" style="color: var(--ink-red); text-decoration: none; font-size: 0.9rem;">Logout</a>
            </div>
        </div>
    </nav>

    <div class="notebook-page">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 2rem;">
            <h1 class="serif">Assignment Management</h1>
            <button class="btn" style="width: auto;" onclick="document.getElementById('createModal').style.display='block'">+ Create Assignment</button>
        </div>

        <h2 class="serif" style="margin-bottom: 1.5rem; color: var(--pencil-gray);">Recent Submissions</h2>
        <table style="width: 100%; border-collapse: collapse; background: white; border: 1px solid var(--notebook-border); border-radius: 8px; overflow: hidden;">
            <thead style="background: var(--paper-bg);">
                <tr>
                    <th style="padding: 1rem; text-align: left; border-bottom: 1px solid var(--notebook-border);">Student</th>
                    <th style="padding: 1rem; text-align: left; border-bottom: 1px solid var(--notebook-border);">Assignment</th>
                    <th style="padding: 1rem; text-align: left; border-bottom: 1px solid var(--notebook-border);">Date</th>
                    <th style="padding: 1rem; text-align: left; border-bottom: 1px solid var(--notebook-border);">Status</th>
                    <th style="padding: 1rem; text-align: left; border-bottom: 1px solid var(--notebook-border);">Action</th>
                </tr>
            </thead>
            <tbody>
                <% if (submissions != null) { 
                    for (Submission s : submissions) { %>
                    <tr>
                        <td style="padding: 1rem; border-bottom: 1px solid var(--paper-line);"><%= s.getStudentName() %></td>
                        <td style="padding: 1rem; border-bottom: 1px solid var(--paper-line);"><%= s.getAssignmentTitle() %></td>
                        <td style="padding: 1rem; border-bottom: 1px solid var(--paper-line);"><%= s.getSubmissionDate() %></td>
                        <td style="padding: 1rem; border-bottom: 1px solid var(--paper-line);">
                            <span class="status-badge <%= s.getStatus().equals("Graded") ? "status-graded" : "status-submitted" %>"><%= s.getStatus() %></span>
                        </td>
                        <td style="padding: 1rem; border-bottom: 1px solid var(--paper-line);">
                            <a href="<%= s.getFilePath() %>" target="_blank" style="color: var(--ink-blue); font-size: 0.9rem;">View File</a>
                        </td>
                    </tr>
                <% } } %>
            </tbody>
        </table>
    </div>

    <!-- Create Assignment Modal -->
    <div id="createModal" style="display:none; position:fixed; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.5); z-index:1000;">
        <div style="background:white; width:500px; margin:50px auto; padding:2rem; border-radius:12px; border: 1px solid var(--notebook-border);">
            <h2 class="serif" style="margin-bottom: 1.5rem;">New Assignment</h2>
            <form action="CreateAssignmentServlet" method="POST">
                <div class="form-group">
                    <label>Title</label>
                    <input type="text" name="title" required>
                </div>
                <div class="form-group">
                    <label>Description</label>
                    <textarea name="description" rows="4" required></textarea>
                </div>
                <div class="form-group">
                    <label>Due Date</label>
                    <input type="datetime-local" name="dueDate" required>
                </div>
                <div class="form-group">
                    <label>Allowed Formats (comma separated)</label>
                    <input type="text" name="formats" value="pdf, doc, docx, zip" required>
                </div>
                <div style="display:flex; gap: 1rem;">
                    <button type="button" class="btn" style="background:var(--pencil-gray);" onclick="document.getElementById('createModal').style.display='none'">Cancel</button>
                    <button type="submit" class="btn">Post Assignment</button>
                </div>
            </form>
        </div>
    </div>
</body>
</html>
