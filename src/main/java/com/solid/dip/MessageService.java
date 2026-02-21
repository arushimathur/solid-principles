package com.solid.dip;

// Dependency Inversion Principle Example
// High-level modules should not depend on low-level modules
// Both should depend on abstractions

public interface MessageService {
    void sendMessage(String message);
}