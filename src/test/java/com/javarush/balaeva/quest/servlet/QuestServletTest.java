package com.javarush.balaeva.quest.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class QuestServletTest {

    @Mock
    private QuestServlet servlet;
    @Mock
    private HttpServletRequest request;
    @Mock
    private HttpServletResponse response;
    @Mock
    private RequestDispatcher dispatcher;
    @Mock
    private ServletConfig servletConfig;
    @Mock
    private ServletContext servletContext;

    @Mock
    private HttpSession session;

    @BeforeEach
    void setUp() throws ServletException {
        servlet = new QuestServlet();

        when(servletConfig.getServletContext()).thenReturn(servletContext);
        when(request.getSession()).thenReturn(session);

        servlet.init(servletConfig);
    }

    @Test //Проверяем, что запрос корректно отрабатывает для обычного вопроса
    void questServletCorrectRequestTest() throws ServletException, IOException {
            when(request.getParameter("questionid")).thenReturn("1");
            when(servletContext.getRequestDispatcher("/quest.jsp")).thenReturn(dispatcher);

            servlet.doGet(request, response);

            verify(request).setAttribute(eq("question"), any());
            verify(request).setAttribute(eq("answerscount"), any());
            verify(servletContext).getRequestDispatcher("/quest.jsp");

            verify(dispatcher).forward(request, response);
    }

    @Test //Проверяем, что запрос корректно отрабатывает для конечного вопроса
    void questServletFinalQuestionRequestTest() throws ServletException, IOException {
        when(request.getParameter("questionid")).thenReturn("6");
        when(session.getAttribute("gamescounter")).thenReturn("2");
        when(session.getAttribute("won")).thenReturn("1");
        when(servletContext.getRequestDispatcher("/finish.jsp")).thenReturn(dispatcher);

        servlet.doGet(request, response);

        verify(session).setAttribute("gamescounter", "3");
        verify(session).setAttribute("won", "2");
        verify(servletContext).getRequestDispatcher("/finish.jsp");

        verify(dispatcher).forward(request, response);
    }
}
