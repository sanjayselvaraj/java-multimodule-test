package com.example.api;

/**
 * User service API for core module.
 * Used by other modules for user operations.
 */
public class UserService {
    
    /**
     * Get user by ID.
     */
    public User getUserById(Long id) {
        return new User(id, "Test User");
    }
    
    /**
     * Create a new user.
     */
    public User createUser(String name) {
        return new User(1L, name);
    }
    
    /**
     * Private method - should NOT be exported.
     */
    private void internalCleanup() {
        // internal implementation
    }
}
