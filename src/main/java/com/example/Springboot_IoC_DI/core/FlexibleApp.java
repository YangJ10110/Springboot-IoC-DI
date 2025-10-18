package com.example.Springboot_IoC_DI.core;

import com.example.Springboot_IoC_DI.services.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service // 💡 This makes FlexibleApp a component/bean managed by Spring.
public class FlexibleApp {
    // 1. Dependency is declared as the interface (the Abstraction)
    private final NotificationService service;

    // 💡 Spring finds the EmailService bean and passes it here automatically.
    // NOTE: If you have two beans (Email and SMS), Spring won't know which to pick yet!
    @Autowired
    public FlexibleApp(NotificationService service){
        this.service = service;
    }

    public String runReport(){

        System.out.println("-- Running Flexible Application --");
        String result = service.send("System Alert: HIGH CPU USAGE");
        System.out.println("Result: " + result);
        return result;
    }
}
