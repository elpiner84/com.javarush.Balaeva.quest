<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page isELIgnored="false" %>

<html>
<head>
    <title>End</title>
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
<form class="big-text" action="QuestServlet">
    <input type="hidden" name="questionid" value="1">
    <button type="submit">Попробовать еще раз</button>
</form>
<br><br><br><br>
Игрок: ${sessionScope.player}<br>
Всего сыграно игр: ${sessionScope.gamescounter}<br>
Побед: ${sessionScope.won}<br>
Поражений: ${sessionScope.lost}<br>
</body>
</html>
