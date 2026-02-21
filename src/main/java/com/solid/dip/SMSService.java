package com.solid.dip;

// Low-level module: SMS implementation
public class SMSService implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("SMS sent: " + message);
    }
}