package com.javarush.balaeva.quest.entity;

public class Answer {
    private long id;
    private String text;
    private long nextQuestionId;

    public Answer(){

    }
    //геттеры для jsp
    public long getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public long getNextQuestionId() {
        return nextQuestionId;
    }
}
