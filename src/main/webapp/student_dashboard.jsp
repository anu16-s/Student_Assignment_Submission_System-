<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.portal.model.UserModels.*" %>
<%@ page import="java.util.List" %>

<%
    Student student = (Student) session.getAttribute("user");

    if(student == null){
        response.sendRedirect("index.jsp");
        return;
    }

    List<Assignment> assignments = (List<Assignment>)request.getAttribute("assignments");
    String initials = student.getName().substring(0,1).toUpperCase();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard | Scholar's Portal</title>
<link rel="stylesheet" href="css/style.css">
</head>

<body>

<nav class="dashboard-nav">
    <h2 class="serif" style="color: var(--ink-blue);">Scholar's Portal</h2>

    <div class="user-profile">

        <div class="avatar">
            <%= initials %>
        </div>

        <div class="dropdown-menu">
            <p><strong><%= student.getName() %></strong></p>
            <p style="color: var(--pencil-gray); font-size:0.9rem;">
                <%= student.getClassroom() %>
            </p>

            <hr style="margin:8px 0;">

            <a href="LogoutServlet"
               style="color:red;text-decoration:none;">
                Logout
            </a>

        </div>

    </div>

</nav>



<div class="notebook-page">

<h1 class="serif" style="margin-bottom:30px;">
My Assignments
</h1>

<div class="assignments-grid">

<%
if(assignments!=null){

for(Assignment a:assignments){
%>

<div class="assignment-card">

<div style="display:flex;justify-content:space-between;align-items:flex-start;">

<div>

<h3 style="color:var(--ink-blue);">
<%=a.getTitle()%>
</h3>

<p style="color:gray;">
Subject :
<%=a.getSubject()%>
</p>

</div>


<%
if("Submitted".equalsIgnoreCase(a.getStatus())){
%>

<span class="status-badge status-submitted">
Submitted
</span>

<%
}
else if("Graded".equalsIgnoreCase(a.getStatus())){
%>

<span class="status-badge status-graded">
Graded
</span>

<%
}
else{
%>

<span class="status-badge status-pending">
Pending
</span>

<%
}
%>

</div>

<p style="margin:20px 0;">
<%=a.getDescription()%>
</p>


<div style="display:flex;justify-content:space-between;align-items:center;">

<span style="color:red;">
Due :
<%=a.getDueDate()%>
</span>


<%

if(a.isDeadlinePassed()){

%>

<button class="btn"
style="background:gray;cursor:not-allowed;"
disabled>

Deadline Crossed

</button>

<%

}

else if("Submitted".equalsIgnoreCase(a.getStatus())
|| "Graded".equalsIgnoreCase(a.getStatus())){

%>

<button class="btn"
style="background:gray;cursor:not-allowed;"
disabled>

Already Submitted

</button>

<%

}

else{

%>

<button class="btn"
onclick="openUploadModal(<%=a.getId()%>,'<%=a.getAllowedFormats()%>')">

Submit Now

</button>

<%

}

%>

</div>

</div>

<%
}
}
%>

</div>

</div>



<!-- Upload Modal -->

<div id="uploadModal"
style="display:none;
position:fixed;
top:0;
left:0;
width:100%;
height:100%;
background:rgba(0,0,0,.5);
z-index:1000;">

<div
style="background:white;
width:400px;
margin:100px auto;
padding:30px;
border-radius:10px;">

<h2>Upload Submission</h2>

<form action="SubmitAssignmentServlet"
method="post"
enctype="multipart/form-data">

<input
type="hidden"
name="assignmentId"
id="modalAssignmentId">

<div class="form-group">

<label>Select File</label>

<input
type="file"
name="file"
id="fileInput"
required>

<p id="formatHint"></p>

</div>

<div style="display:flex;gap:10px;">

<button
type="button"
class="btn"
style="background:gray;"
onclick="closeModal()">

Cancel

</button>

<button
type="submit"
class="btn">

Upload

</button>

</div>

</form>

</div>

</div>



<%

String success=request.getParameter("success");

if("1".equals(success)){

%>

<script>

alert("Assignment submitted successfully!");

</script>

<%

}

%>

<%

String error=request.getParameter("error");

if(error!=null){

%>

<script>

alert("<%=error%>");

</script>

<%

}

%>


<script>

function openUploadModal(id,formats){

document.getElementById("modalAssignmentId").value=id;

document.getElementById("formatHint").innerHTML=
"Allowed Formats : "+formats;

document.getElementById("fileInput").accept=
formats.split(",").map(f=>"."+f.trim()).join(",");

document.getElementById("uploadModal").style.display="block";

}

function closeModal(){

document.getElementById("uploadModal").style.display="none";

}

</script>

</body>
</html>