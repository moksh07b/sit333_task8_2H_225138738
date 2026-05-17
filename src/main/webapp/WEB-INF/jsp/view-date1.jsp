<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Date Utility Question 1</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
        }

        .container {
            width: 1000px;
            margin: 60px auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        input {
            width: 100%;
            padding: 8px;
            margin-bottom: 12px;
        }

        input[type="submit"] {
            background: #2563eb;
            color: white;
            border: none;
            cursor: pointer;
        }

        .message {
            color: red;
            margin-bottom: 15px;
        }

        .question {
            background: #eef2ff;
            padding: 12px;
            border-radius: 8px;
        }
    </style>
</head>

<body>
<div class="container">

    <h2>Date Utility Challenge 1</h2>
    <p>Current Score: ${score} / 6</p>
    <p>Attempts Remaining: ${attemptsRemaining}</p>
    <div class="message">${message}</div>

    <p class="question">
        A university assignment was submitted on the date below.
        The tutor gives the student 14 days to resubmit the work.
        What is the resubmission deadline?
    </p>

    <form action="/date1" method="post">
        <label>Submission Date:</label>
        <input type="date" id="date" name="date">

        <label>Resubmission Deadline:</label>
        <input type="text" id="result" name="result" placeholder="yyyy-MM-dd">

        <input type="submit" value="Submit Answer">
    </form>

</div>
</body>
</html>