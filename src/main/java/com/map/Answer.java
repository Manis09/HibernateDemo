package com.map;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
@Entity
public class Answer {
    @Id
    private int ans_id;
    private String answer;

    /*private Question question;*/

    public Answer() {
    }

    public Answer(int ans_id, String answer) {
        this.ans_id = ans_id;
        this.answer = answer;
    }

    public int getAns_id() {
        return ans_id;
    }

    public void setAns_id(int ans_id) {
        this.ans_id = ans_id;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}
