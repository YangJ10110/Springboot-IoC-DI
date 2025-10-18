package com.example.Springboot_IoC_DI.services;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class PushService implements NotificationService{
    @Override
    public String send(String message){
        return "SPRING PUSH: Sent '"+message+"' to mobile device,";
    }
}
