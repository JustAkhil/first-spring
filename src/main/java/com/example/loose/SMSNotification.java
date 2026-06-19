package com.example.loose;

public class SMSNotification implements NotificationService{

    @Override
    public void send(String message) {
        System.out.println("Sending SMS notification: " + message);
    }
}
