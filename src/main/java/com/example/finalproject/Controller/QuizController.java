package com.example.finalproject.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import com.example.finalproject.Model.User;
import com.example.finalproject.Model.Question;
import com.example.finalproject.Service.QuestionsService;
import com.example.finalproject.Service.QuizUserDetailsService;
import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class QuizController {
    private final QuestionsService questionsService = new QuestionsService();
    private final QuizUserDetailsService userService = new QuizUserDetailsService();

    // GET: Login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    // GET: Registration page
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    // POST: Register user
    @PostMapping("/register")
    public User registerUser(@RequestParam String email, @RequestParam String username, @RequestParam String password, @RequestParam String role) {
        return userService.registerUser(email, username, password, role);
    }

    // GET: Add Quiz page
    @GetMapping("/addQuiz")
    public String showAddQuizPage() {
        return "addQuiz";
    }

    // POST: Add quiz question
    @PostMapping("/addQuiz")
    public String addQuiz(@RequestBody Question question) {
        questionsService.addQuiz(question);
        return "Quiz question added.";
    }

    // GET: Edit Quiz page
    @GetMapping("/editQuiz")
    public String showEditQuizPage() {
        return "editQuiz";
    }

    // PUT: Edit quiz question
    @PutMapping("/editQuiz")
    public String editQuiz(@RequestBody Question question, @RequestParam Integer newID) {
        questionsService.editQuiz(question, newID);
        return "Quiz question edited.";
    }

    // DELETE: Remove quiz question
    @DeleteMapping("/deleteQuiz")
    public String deleteQuiz(@RequestParam Integer id) {
        questionsService.deleteQuiz(id);
        return "Quiz question deleted.";
    }

    // GET: Retrieve quiz questions (home page)
    @GetMapping("/home")
    public List<Question> getQuizQuestions(@RequestParam String role) {
        // For admin, return all questions; for user, filter as needed
        List<Question> questions = questionsService.loadQuizzes();
        if ("admin".equalsIgnoreCase(role)) {
            return questions;
        } else {
            // For regular users, return a subset or filtered questions
            return questions.subList(0, Math.min(questions.size(), 5));
        }
    }

    // POST: Submit answers
    @PostMapping("/submitAnswers")
    public String submitAnswers(@RequestBody List<String> answers) {
        // Dummy implementation for answer submission
        return "Answers submitted.";
    }

    // GET: Result page
    @GetMapping("/result")
    public String showResultPage() {
        return "result";
    }
}
