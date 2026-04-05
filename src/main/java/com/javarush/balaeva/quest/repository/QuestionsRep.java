package com.javarush.balaeva.quest.repository;

import com.javarush.balaeva.quest.entity.Question;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

public class QuestionsRep {
    //создаем поток для чтения json и маппер
    InputStream is = getClass().getClassLoader().getResourceAsStream("Questions.json");
    ObjectMapper mapper = new ObjectMapper();

    //начитываем список вопросов из Questions.json
    private List<Question> questions = Arrays.asList(mapper.readValue(is, Question[].class));

    public QuestionsRep() throws IOException {
    }

    //Поиск вопроса по id
    public Question getQuestionById(long id) {
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            if(id == question.getId()) {
                return question;
            }
        }
        return null;
    }
}

