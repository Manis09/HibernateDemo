package com.map;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Question {
    @Id
    private int q_id;
    private String question;

    @OneToOne(cascade = CascadeType.ALL)
    private Answer answer;

    public Question() {
    }

    public Question(int q_id, String question, Answer answer) {
        this.q_id = q_id;
        this.question = question;
        this.answer = answer;
    }

    public int getQ_id() {
        return q_id;
    }

    public void setQ_id(int q_id) {
        this.q_id = q_id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public Answer getAnswer() {
        return answer;
    }

    public void setAnswer(Answer answer) {
        this.answer = answer;
    }
}
