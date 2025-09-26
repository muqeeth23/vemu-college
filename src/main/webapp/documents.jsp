<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Documents - Vemu College</title>
    <link rel="stylesheet" href="assets/style.css">
</head>
<body>
    <div class="form-box">
        <h2>Available Course Documents</h2>
        <ul>
            <%
                List<String> docs = (List<String>)request.getAttribute("docs");
                if(docs != null && docs.size() > 0){
                    for(String doc : docs){
            %>
                <li><a href="pdfs/<%= doc %>" target="_blank"><%= doc %></a></li>
            <%
                    }
                } else {
            %>
                <li>No documents available.</li>
            <%
                }
            %>
        </ul>
        <a href="index.jsp" class="btn">Back to Home</a>
    </div>
</body>
</html>
