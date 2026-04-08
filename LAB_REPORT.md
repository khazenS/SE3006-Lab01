# LAB REPORT: Layered Architecture

## 1. Project Overview
In this lab working we create 3 layered software architecture with native Java. Basic purpose is to understand how to manage requirements between all layers as manually.

## 2. Implementation Details

### Task 1: Persistence Layer
- A HashMap<Long, Product> was implemented within the ProductRepository class to simulate an in-memory database.

- The save() and findById() methods were developed to handle basic data access operations.

### Task 2: Business Layer

- The OrderService class was designed to receive its ProductRepository dependency via Constructor Injection.

- The placeOrder method implements the core business logic, including stock availability checks and stock reduction.

### Task 3: Presentation Layer

- The OrderController acts as the entry point for user requests.

- A try-catch mechanism was implemented to handle exceptions thrown by the business layer and provide appropriate feedback to the user.

### Task 4: Main (Bootstrapping)

- System wiring was performed in the Main class by instantiating objects from the bottom layer up (Repository -> Service -> Controller).

- The system’s functionality was verified by invoking the handleUserRequest() method.

## 3. Observations & Conclusion

- Strict Layering: It was observed that data flow is unidirectional (top to bottom), ensuring that lower layers remain independent of upper layers.

- Manual Dependency Injection: Hand-wiring the dependencies in the Main class provided a clear understanding of object relationships and promoted loose coupling between architectural layers.