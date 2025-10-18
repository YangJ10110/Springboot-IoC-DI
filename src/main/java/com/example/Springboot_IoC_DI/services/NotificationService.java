package com.example.Springboot_IoC_DI.services;

import org.springframework.stereotype.Service;

@Service
public interface NotificationService {
    String send(String message);

}
