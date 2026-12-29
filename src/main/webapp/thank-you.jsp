
<%@ page contentType="text/html;charset=UTF-8" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Thank You - SlotBook</title>

    <link rel="stylesheet" href="css/style.css">

    <style>
        .thankyou-container {
            width: 90%;
            max-width: 450px;
            margin: 100px auto;
            padding: 40px;
            text-align: center;
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }

        .thankyou-container h1 {
            color: #2d8c78;
        }

        .thankyou-container p {
            color: #555;
            margin: 20px 0;
        }

        .login-button {
            display: inline-block;
            padding: 12px 25px;
            background: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .login-button:hover {
            background: #0056b3;
        }
    </style>
</head>

<body>

    <div class="thankyou-container">

        <h1>Thank You for Visiting!</h1>

        <p>You have successfully logged out of SlotBook.</p>

        <p>We hope to see you again.</p>

        <a href="login.jsp" class="login-button">
            Login Again
        </a>

    </div>

</body>
</html>
