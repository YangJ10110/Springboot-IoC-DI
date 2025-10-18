package com.example.Springboot_IoC_DI;

import com.example.Springboot_IoC_DI.core.HardCodedApp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootIoCDiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootIoCDiApplication.class, args);
		new HardCodedApp().runReport();

	}

}
