package com.example.web;

import com.example.api.UserService;
import com.example.api.User;

/**
 * Web controller that uses UserService from core-api.
 * This creates coupling: user-service → core-api via UserService
 */
public class UserController {
    
    private UserService userService;
    
    public UserController() {
        this.userService = new UserService();
    }
    
    public User handleGetUser(Long id) {
        return userService.getUser(id);
    }
}
