package com.example.finalproject.Service;

import com.example.finalproject.Model.User;

public class QuizUserDetailsService {

    public String loadUserByUsername(String username, String password) {
        // Dummy implementation for loading user details
        return "User details for: " + username + ", Password: " + password;
    }

     public User registerUser(String email, String username, String password, String role) {
         User newUser = new User(email, username, password, role);
         return newUser;
     }
}
