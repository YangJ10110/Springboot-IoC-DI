package com.example.Springboot_IoC_DI.services;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service //A class as a Spring Bean (a service that needs dependencies)
public class SMSService implements NotificationService{
    @Override
    public String send(String message) {
        return "SPRING SMS: Sent '"+ message + "' to phone provider.";
    }
}
