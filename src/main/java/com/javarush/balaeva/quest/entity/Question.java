package com.javarush.balaeva.quest.entity;

public class Question {
    private long id;
    private String text;
    private Answer[] answers;
    private boolean win;

    public Question(){
    }

    public long getId() {
        return id;
    }

    public Answer[] getAnswers() {
        return answers;
    }

    //геттер для jsp
    public String getText() {
        return text;
    }

    public boolean getWin() {
        return win;
    }
}
