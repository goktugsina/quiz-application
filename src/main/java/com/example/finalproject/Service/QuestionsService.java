package com.example.finalproject.Service;

import java.util.HashMap;
import java.util.List;

import com.example.finalproject.Model.Question;

public class QuestionsService {
    HashMap<Question, Integer> questions = new HashMap<>();

    public List<Question> loadQuizzes() {
        return questions.keySet().stream().toList();
    }

    public void addQuiz(Question question) {
        questions.put(question, question.getId());
    }

    public void editQuiz(Question question, Integer newID) {
        if (questions.containsKey(question)) {
            questions.put(question, newID);
        }
    }

    public void deleteQuiz(Integer ID) {
        questions.values().remove(ID);
    }
}
