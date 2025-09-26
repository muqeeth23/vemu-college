<!DOCTYPE html>
<html>
<head>
    <title>Admin Upload - Vemu College</title>
    <link rel="stylesheet" href="assets/style.css">
</head>
<body>
    <div class="form-box">
        <h2>Upload Course Document (PDF)</h2>
        <form method="post" action="admin/upload" enctype="multipart/form-data">
            <label>PDF Document:</label>
            <input type="file" name="pdfDocument" accept="application/pdf" required>
            <input class="btn" type="submit" value="Upload">
        </form>
        <% if(request.getParameter("success") != null){ %>
        <p style="color:green;">Upload successful!</p>
        <% } %>
        <p><a href="documents-list">View Documents</a></p>
    </div>
</body>
</html>
