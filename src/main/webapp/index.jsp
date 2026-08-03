<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Academic Portal | Login & Register</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%
String error = request.getParameter("error");
if (error != null) {
%>

<p style="color:red; text-align:center; margin-bottom:15px;">
    <%= error %>
</p>

<%
}
%>
<%
String msg = request.getParameter("msg");
if (msg != null) {
%>

<p style="color:green; text-align:center; margin-bottom:15px;">
    <%= msg %>
</p>

<%
}
%>
    <div class="notebook-page">
        <div class="landing-container">
            <div class="illustration-side">
                <h1 style="font-size: 3.5rem; color: var(--ink-blue); margin-bottom: 1rem;">The Scholar's Portal</h1>
                <p style="font-size: 1.2rem; color: var(--pencil-gray); margin-bottom: 2rem;">Manage your assignments with the grace of a traditional notebook and the power of modern technology.</p>
                
                <img src="${pageContext.request.contextPath}\images\landing_illustration.png"
     alt="Student studying">
            </div>

            <div class="auth-side">
                <div class="tabs">
                    <button class="tab-btn active" onclick="showTab('login')">Login</button>
                    <button class="tab-btn" onclick="showTab('register')">Register</button>
                </div>

                <!-- Login Form -->
                <div id="login-tab" class="auth-content">
                    <div class="tabs" style="margin-bottom: 1.5rem; border-bottom: 1px solid var(--paper-line);">
                        <button class="tab-btn active" id="student-login-btn" onclick="setRole('student', 'login')">Student</button>
                        <button class="tab-btn" id="teacher-login-btn" onclick="setRole('teacher', 'login')">Teacher</button>
                    </div>
                    <form action="LoginServlet" method="POST">
                        <input type="hidden" name="role" id="login-role" value="student">
                        <div class="form-group">
                            <label>Name</label>
                            <input type="text" name="name" required placeholder="Enter your full name">
                        </div>
                        <div class="form-group">
                            <label>Password</label>
                            <input type="password" name="password" required placeholder="••••••••">
                        </div>
                        <button type="submit" class="btn">Sign In</button>
                    </form>
                </div>

                <!-- Register Form -->
                <div id="register-tab" class="auth-content" style="display: none;">
                    <div class="tabs" style="margin-bottom: 1.5rem; border-bottom: 1px solid var(--paper-line);">
                        <button class="tab-btn active" id="student-reg-btn" onclick="setRole('student', 'reg')">Student</button>
                        <button class="tab-btn" id="teacher-reg-btn" onclick="setRole('teacher', 'reg')">Teacher</button>
                    </div>
                    
                    <!-- Student Registration -->
                    <form id="student-reg-form" action="RegisterServlet" method="POST">
                        <input type="hidden" name="role" value="student">
                        <div class="form-group">
                            <label>Full Name</label>
                            <input type="text" name="name" required>
                        </div>
                        <div class="form-group">
                            <label>Classroom</label>
                            <input type="text" name="classroom" required>
                        </div>
                        <div class="form-group">
                            <label>Roll Number</label>
                            <input type="text" name="rollNumber" required>
                        </div>
                        <div class="form-group">
                            <label>Email</label>
                            <input type="email" name="email" required>
                        </div>
                        <div class="form-group">
                            <label>Password</label>
                            <input type="password" name="password" required>
                        </div>
                        <button type="submit" class="btn">Register as Student</button>
                    </form>

                    <!-- Teacher Registration -->
                    <form id="teacher-reg-form" action="RegisterServlet" method="POST" style="display: none;">
                        <input type="hidden" name="role" value="teacher">
                        <div class="form-group">
                            <label>Full Name</label>
                            <input type="text" name="name" required>
                        </div>
                        <div class="form-group">
                            <label>Email</label>
                            <input type="email" name="email" required>
                        </div>
                        <div class="form-group">
                            <label>Subject</label>
                            <input type="text" name="subject" required>
                        </div>
                        <div class="form-group">
                            <label>Password</label>
                            <input type="password" name="password" required>
                        </div>
                        <button type="submit" class="btn">Register as Teacher</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script>
        function showTab(tab) {
            document.querySelectorAll('.auth-content').forEach(c => c.style.display = 'none');
            document.getElementById(tab + '-tab').style.display = 'block';
            document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
            event.target.classList.add('active');
        }

        function setRole(role, type) {
            if (type === 'login') {
                document.getElementById('login-role').value = role;
                document.getElementById('student-login-btn').classList.toggle('active', role === 'student');
                document.getElementById('teacher-login-btn').classList.toggle('active', role === 'teacher');
            } else {
                document.getElementById('student-reg-form').style.display = role === 'student' ? 'block' : 'none';
                document.getElementById('teacher-reg-form').style.display = role === 'teacher' ? 'block' : 'none';
                document.getElementById('student-reg-btn').classList.toggle('active', role === 'student');
                document.getElementById('teacher-reg-btn').classList.toggle('active', role === 'teacher');
            }
        }
    </script>
</body>
</html>

