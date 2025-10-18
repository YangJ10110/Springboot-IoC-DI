package com.example.Springboot_IoC_DI.core;


// Tightly Coupled: Imports the concrete class and uses 'new'
public class HardCodedApp  {

    // ❌ Tight Coupling: The client creates its own dependency
    private HardCodedService emailer = new HardCodedService();

    public void runReport() {
        System.out.println("--- Running HardCodedApp (TIGHTLY COUPLED) ---");
        String result = emailer.send("System Alert: High CPU usage.");
        System.out.println("Result: " + result);
        System.out.println("----------------------------------------------");
    }
}
