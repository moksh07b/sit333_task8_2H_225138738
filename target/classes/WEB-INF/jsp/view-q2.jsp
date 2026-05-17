<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Math Question 2</title>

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
        }

        .question {
            background: #eef2ff;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 15px;
        }

        .status {
            background: #f8fafc;
            padding: 10px;
            border-radius: 8px;
            margin-bottom: 15px;
        }
    </style>
</head>

<body>
<div class="container">

    <h2>Math Challenge 2</h2>

    <div class="status">
        <p>Current Score: ${score} / 6</p>
        <p>Attempts Remaining: ${attemptsRemaining}</p>
    </div>

    <div class="message">${message}</div>

    <p class="question">
        Subtract the second number from the first number and enter the correct result.
    </p>

    <form action="/q2" method="post">
        <label for="number1">First number:</label>
        <input type="text" id="number1" name="number1">

        <label for="number2">Second number:</label>
        <input type="text" id="number2" name="number2">

        <label for="result">Subtraction Result:</label>
        <input type="text" id="result" name="result">

        <input type="submit" value="Submit Answer">
    </form>

</div>
</body>
</html>