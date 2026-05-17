<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>STEM Game Login</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
        }

        .container {
            width: 500px;
            margin: 60px auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        h2 {
            text-align: center;
        }

        input {
            width: 100%;
            padding: 8px;
            margin-bottom: 12px;
            box-sizing: border-box;
        }

        input[type="submit"] {
            background: #2563eb;
            color: white;
            border: none;
            cursor: pointer;
            font-weight: bold;
        }

        .message {
            color: red;
            margin-bottom: 15px;
            text-align: center;
        }

        .question {
            background: #eef2ff;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 15px;
        }
    </style>
</head>

<body>
<div class="container">

    <h2>STEM Game Login</h2>

    <div class="message">${message}</div>

    <p class="question">
        Login to start the STEM challenge. You will complete math, date utility, and science questions.
    </p>

    <form action="/login" method="post">
        <label for="username">User name:</label>
        <input type="text" id="username" name="username">

        <label for="passwd">Password:</label>
        <input type="password" id="passwd" name="passwd">

        <label for="dob">Date of Birth:</label>
        <input type="date" id="dob" name="dob">

        <input type="submit" value="Login">
    </form>

</div>
</body>
</html>