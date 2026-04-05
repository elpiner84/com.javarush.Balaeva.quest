<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page isELIgnored="false" %>

<html>
<head>
    <title>Title</title>
</head>
<body>
<style>
    .big-text {
        font-size: large;
    }
</style>
<p class="big-text" style="max-width: 600px; width: 100%;">
    ${question.text}<br>
</p>
<form action="QuestServlet" value="/quest">
    <c:forEach var="answer" items="${question.answers}">
        <input type="radio" name="questionid" value="${answer.nextQuestionId}" >
        <label class="big-text" >${answer.text}</label><br>
    </c:forEach><br>
    <button type="submit">Ответить</button>
</form>
<br><br><br><br>
Игрок: ${sessionScope.player}<br>
Всего сыграно игр: ${sessionScope.gamescounter}<br>
Побед: ${sessionScope.won}<br>
Поражений: ${sessionScope.lost}<br>

</body>
</html>