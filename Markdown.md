
## 🔬 IoC/DI Laboratory - Spring Boot with Comparison

We will keep the tightly coupled component (`HardCodedApp`) and the manual `EmailService` class inside the `core` package to represent the _problem_ we are solving. The rest of the services will be proper Spring beans.

### Step 1: Project Structure and Setup

The structure remains the same, but notice the `HardCodedApp` and its tightly-coupled `EmailService` are intentionally placed in the `core` package for our demonstration of bad practice.

| **Package**                   | **Purpose**                                                                                   |
| ----------------------------- | --------------------------------------------------------------------------------------------- |
| `com.example.main.core`       | Contains the main logic (`FlexibleApp`) **AND** the tightly coupled example (`HardCodedApp`). |
| `com.example.main.services`   | Contains the contracts and Spring-managed service implementations.                            |
| `com.example.main.controller` | Contains the web access point (`NotificationController`).                                     |

---

### Step 2: Define and Implement Services (Mixed Approach)

We'll define the interface and then create two types of service implementations: one **hardcoded** and two **Spring Beans**.

#### 2.1 The Interface

**File:** `com/example/main/services/NotificationService.java`



```Java
package com.example.main.services;

public interface NotificationService {
    String send(String message);
}
```

#### 2.2 The Hardcoded (Tightly Coupled) Service

This is the non-Spring dependency that is tightly coupled inside `HardCodedApp`. **It has no Spring annotations.**

**File:** (Inside `com/example/main/core/` for the purpose of the hardcoded example)

```Java
package com.example.main.core;

import com.example.main.services.NotificationService;

// NO Spring annotations here.
class HardcodedEmailService implements NotificationService {
    @Override
    public String send(String message) {
        return "HARDCODED EMAIL: Sent '" + message + "' directly (Bad practice).";
    }
}
```

#### 2.3 The Spring-Managed Services (Beans)

These are the proper, loosely coupled implementations.

**File 1: `com/example/main/services/SMSService.java`**

```Java
package com.example.main.services;

import org.springframework.stereotype.Service;

@Service
public class SMSService implements NotificationService {
    @Override
    public String send(String message) {
        return "SPRING SMS: Sent '" + message + "' to phone provider.";
    }
}
```

**File 2: `com/example/main/services/PushService.java`** (A third service, for more clarity)

```Java
package com.example.main.services;

import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Primary; // Default choice

@Service
@Primary // Tells Spring: use this one when an interface is requested without a specific name
public class PushService implements NotificationService {
    @Override
    public String send(String message) {
        return "SPRING PUSH: Sent '" + message + "' to mobile device.";
    }
}
```

**🤔 Observe & Question:** Why can we put the `HardcodedEmailService` inside the `core` package without Spring complaining, while the `SMSService` and `PushService` must be annotated?

---

### Step 3: Implement the Clients

We keep both the rigid and the flexible client to demonstrate the difference in design.

#### 3.1 The Tightly Coupled Client (Before IoC)

This client breaks the IoC principle by creating its own dependency.

**File: `com/example/main/core/HardCodedApp.java`**

```Java
package com.example.main.core;

// Tightly Coupled: Imports the concrete class and uses 'new'
public class HardCodedApp {

    // ❌ Tight Coupling: The client creates its own dependency
    private HardcodedEmailService emailer = new HardcodedEmailService(); 

    public void runReport() {
        System.out.println("--- Running HardCodedApp (TIGHTLY COUPLED) ---");
        String result = emailer.send("System Alert: High CPU usage.");
        System.out.println("Result: " + result);
        System.out.println("----------------------------------------------");
    }
}
```

#### 3.2 The Loosely Coupled Client (After DI)

This client adheres to IoC and DI principles. It is annotated as a Spring bean.

**File: `com/example/main/core/FlexibleApp.java`**

```Java
package com.example.main.core;

import com.example.main.services.NotificationService;
import org.springframework.stereotype.Component;

@Component
public class FlexibleApp {

    private final NotificationService service;

    // 💡 Dependency Injection via Constructor: Spring provides the dependency.
    public FlexibleApp(NotificationService service) { 
        this.service = service;
    }

    public String runReport() { // Returns String for the Controller
        String result = service.send("System Alert: High CPU usage.");
        return "Flexible App Output: " + result;
    }
}
```

**🤔 Observe & Question:** In `FlexibleApp`, if we wanted to switch from using the `PushService` (which has `@Primary`) to the `SMSService`, which two lines of code would you have to add or change?

---

### Step 4: The Web Access Point

The controller uses the `FlexibleApp` client bean.

**File: `com/example/main/web/NotificationController.java`**

```Java
package com.example.main.web;

import com.example.main.core.FlexibleApp;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

    private final FlexibleApp flexibleApp;

    // IoC in action: Spring injects the FlexibleApp bean here.
    public NotificationController(FlexibleApp flexibleApp) {
        this.flexibleApp = flexibleApp;
    }

    @GetMapping("/run-report")
    public String runReport() {
        return flexibleApp.runReport(); 
    }
}
```

---

### Step 5: The Spring Boot Main Application (Displaying Both)

The `main` method now demonstrates both the old, hardcoded way (which requires manual instantiation) and the new, Spring-managed way.

**File: `com/example/main/MainApplication.java`**

```Java
package com.example.main;

import com.example.main.core.HardCodedApp; // We still import the hardcoded client
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext; // New import for access

@SpringBootApplication
public class MainApplication {
    public static void main(String[] args) {

        // 1. --- MANUAL, HARDCODED DEMO (BEFORE IoC) ---
        new HardCodedApp().runReport(); 

        // 2. --- SPRING BOOT STARTUP (AFTER IoC/DI) ---
        // SpringApplication.run starts the IoC Container, which manages all beans.
        ConfigurableApplicationContext context = SpringApplication.run(MainApplication.class, args);
        
        // OPTIONAL: Manually retrieve the injected bean from the container to prove it exists
        // FlexibleApp flexibleApp = context.getBean(FlexibleApp.class);
        // System.out.println("IoC Container Proof: " + flexibleApp.runReport());
        
        // The app is now running and waiting for HTTP requests at /run-report
    }
}
```

**🤔 Observe & Question:** The `HardCodedApp` needed to be manually instantiated with `new HardCodedApp().runReport()`. Why did the `FlexibleApp` **not** need to be instantiated inside the `main` method before being used by the Controller? (This is the definition of **Inversion of Control**.)