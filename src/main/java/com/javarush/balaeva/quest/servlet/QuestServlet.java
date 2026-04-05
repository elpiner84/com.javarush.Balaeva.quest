package com.javarush.balaeva.quest.servlet;

import com.javarush.balaeva.quest.entity.Answer;
import com.javarush.balaeva.quest.entity.Question;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name = "QuestServlet", value = "/QuestServlet")

public class QuestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        //Получаем текущую сессию
        HttpSession currentSession = req.getSession();

        //Получаем из запроса id вопроса
        long questionId = Long.parseLong(req.getParameter("questionid"));

        //Находим запрос в репозитории
        Question currentQuestion = InitServlet.questionsRep.getQuestionById(questionId);
        req.setAttribute("question", currentQuestion);

        //Получаем массив ответов для найденного вопроса
        Answer[] answers = currentQuestion.getAnswers();
        //смотрим, есть ли ответы в массиве.
        int answersCount = answers.length;

        //если ответы есть - прикладываем к запросу их количество и переходим на quest.jsp
        if (answersCount > 0) {
            req.setAttribute("answerscount", answersCount);
            getServletContext().getRequestDispatcher("/quest.jsp").forward(req, resp);
        }
        //если ответов нет, значит вопрос конечный. Проверяем, выиграли или нет, и переходим на finish.jsp
        else {
            //увеличиваем счетчик сыгранных игр на 1
            int gamesCounter = Integer.parseInt(String.valueOf(currentSession.getAttribute("gamescounter")));
            currentSession.setAttribute("gamescounter", String.valueOf(++gamesCounter));
            //проверка на выигрыш
            if (currentQuestion.getWin()) {
                //увеличиваем счетчик побед на 1
                int winsCounter = Integer.parseInt(String.valueOf(currentSession.getAttribute("won")));
                currentSession.setAttribute("won", String.valueOf(++winsCounter));
            }
            else {
                //увеличиваем счетчик поражений на 1
                int failCounter = Integer.parseInt(String.valueOf(currentSession.getAttribute("lost")));
                currentSession.setAttribute("lost", String.valueOf(++failCounter));
            }
            getServletContext().getRequestDispatcher("/finish.jsp").forward(req, resp);
        }
    }
}
