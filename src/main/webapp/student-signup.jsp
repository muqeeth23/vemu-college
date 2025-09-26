<!DOCTYPE html>
<html>
<head>
    <title>Student Signup</title>
    <link rel="stylesheet" href="assets/style.css">
</head>
<body>
    <div class="form-box">
        <h2>Student Signup</h2>
        <form action="student/signup" method="post">
            <label>Name:</label>
            <input type="text" name="name" required>
            <label>Email:</label>
            <input type="email" name="email" required>
            <label>Password:</label>
            <input type="password" name="password" required>
            <input class="btn" type="submit" value="Register">
        </form>
        <% if(request.getAttribute("error") != null){ %>
        <p style="color:red;"><%= request.getAttribute("error") %></p>
        <% } %>
    </div>
</body>
</html>
