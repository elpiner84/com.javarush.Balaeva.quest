package com.javarush.balaeva.quest.servlet;


import com.javarush.balaeva.quest.repository.QuestionsRep;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name = "InitServlet", value="/InitServlet")
public class InitServlet extends HttpServlet {

    // Загружаем вопросы и ответы
    static final QuestionsRep questionsRep;

    static {
        try {
            questionsRep = new QuestionsRep();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //Начальное значение счетчиков для статсистики
    static final String initCounter = "0";

    //id первого вопроса
    static final long FirstQuestion = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Создаем новую сессию
        HttpSession currentSession = req.getSession(true);

        //Прикладываем к сессии имя игрока и начальные значения счетчиков
        currentSession.setAttribute("player", req.getParameter("player"));
        currentSession.setAttribute("gamescounter", initCounter);
        currentSession.setAttribute("won", initCounter);
        currentSession.setAttribute("lost", initCounter);

        // Перенаправляем запрос на основной сервлет QuestServlet
        RequestDispatcher dispatcher = req.getRequestDispatcher("QuestServlet?questionid=" + FirstQuestion);
        dispatcher.forward(req, resp);
    }
}