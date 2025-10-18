package com.example.Springboot_IoC_DI.core;


import com.example.Springboot_IoC_DI.services.NotificationService;


public class HardCodedService implements NotificationService{
    @Override
    public String send(String message){
        return "HARDCODED EMAIL: Sent '" + message + "' directly (Bad practice).";
    }
}
