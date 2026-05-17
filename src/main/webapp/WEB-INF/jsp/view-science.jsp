<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Science Question</title>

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

    <h2>Science Challenge</h2>

    <p>Current Score: ${score} / 6</p>
    <p>Attempts Remaining: ${attemptsRemaining}</p>

    <div class="message">${message}</div>

    <p class="question">
        A robot pushes a box across the floor.
        Calculate the force using the formula:
        Force = Mass × Acceleration.
    </p>

    <form action="/science" method="post">
        <label>Mass:</label>
        <input type="text" id="mass" name="mass" placeholder="Example: 10">

        <label>Acceleration:</label>
        <input type="text" id="acceleration" name="acceleration" placeholder="Example: 5">

        <label>Force:</label>
        <input type="text" id="result" name="result" placeholder="Example: 50">

        <input type="submit" value="Submit Answer">
    </form>

</div>
</body>
</html>