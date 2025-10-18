package com.example.Springboot_IoC_DI.controller;

import com.example.Springboot_IoC_DI.core.FlexibleApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {
    private final FlexibleApp flexibleApp;

    @Autowired
    public NotificationController(FlexibleApp flexibleApp){
        this.flexibleApp = flexibleApp;
    }

    @GetMapping("/run-report")
    public String runReport(){
        return flexibleApp.runReport();
    }
}
