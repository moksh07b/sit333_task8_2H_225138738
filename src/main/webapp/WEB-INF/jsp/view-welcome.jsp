<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>STEM Game</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
        }

        .container {
            width: 600px;
            margin: 60px auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            text-align: center;
        }

        .completed {
            color: green;
            font-size: 28px;
            font-weight: bold;
        }

        .score {
            font-size: 22px;
            margin-top: 20px;
        }

        .performance {
            font-size: 22px;
            margin-top: 10px;
            color: #2563eb;
        }

        a {
            display: inline-block;
            margin-top: 25px;
            padding: 10px 18px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }
    </style>
</head>

<body>
<div class="container">

    <c:choose>
        <c:when test="${completed == true}">
            <div class="completed">STEM Game Completed</div>

            <div class="score">
                Final Score: ${finalScore} / ${totalQuestions}
            </div>

            <div class="performance">
                Performance: ${performance}
            </div>

            <a href="/login">Play Again</a>
        </c:when>

        <c:otherwise>
            <h2>Welcome</h2>
            <p>Server is running...</p>
            <a href="/login">Go to Login</a>
        </c:otherwise>
    </c:choose>

</div>
</body>
</html>