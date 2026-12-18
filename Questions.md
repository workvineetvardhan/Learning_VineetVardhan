# Java OOP, SOLID, Constructors, Keywords & Exception Handling — Practice Questions

A curated list of **50 short interview/practice questions** (10 per topic), progressing from **Basic (1–3)** → **Intermediate (4–7)** → **Hard (8–10)**.

---

## 1. SOLID Principles

1. **Basic:** What does each letter in **SOLID** stand for?
2. **Basic:** In your own words, what problem does the **Single Responsibility Principle (SRP)** try to prevent?
3. **Basic:** How does the **Open/Closed Principle (OCP)** let you add new features (e.g., a new order type) without modifying existing code?
4. **Intermediate:** Give a real-world example of a violation of the **Liskov Substitution Principle (LSP)** using inheritance.
5. **Intermediate:** Why does the **Interface Segregation Principle (ISP)** favor multiple small interfaces over one large "fat" interface?
6. **Intermediate:** What is the difference between **Dependency Inversion Principle (DIP)** and **Dependency Injection (DI)**?
7. **Intermediate:** If a `StockService` class fetches prices from an API, calculates tax, and prints PDF receipts, which SOLID principle is violated and how would you split it?
8. **Hard:** How can checking `instanceof` inside a method signal a violation of both **OCP** and **LSP**?
9. **Hard:** In Java, how do **abstract classes** vs. **interfaces** help enforce DIP in a multi-module project?
10. **Hard:** Can following SRP too aggressively hurt code readability or maintainability? Explain the trade-off.

---

## 2. OOPS (Encapsulation, Inheritance, Abstraction, Polymorphism)

1. **Basic:** What are the four pillars of Object-Oriented Programming in Java?
2. **Basic:** How do you achieve **encapsulation** in a Java class?
3. **Basic:** What is the difference between **method overloading** and **method overriding**?
4. **Intermediate:** Why does Java not support **multiple inheritance of classes**, and how does it solve that with interfaces?
5. **Intermediate:** What is the difference between an **abstract class** and an **interface** (especially considering `default` and `static` methods)?
6. **Intermediate:** How does **dynamic method dispatch** (runtime polymorphism) work in the JVM?
7. **Intermediate:** Why should fields normally be `private` even if you provide public getters and setters for them?
8. **Hard:** Can you override a `private` or `static` method in a subclass? What actually happens if you declare a method with the same signature?
9. **Hard:** What is **data hiding** vs. **encapsulation** vs. **abstraction**? How do they differ conceptually?
10. **Hard:** Why does Java prefer **composition over inheritance** ("HAS-A" over "IS-A") in many enterprise designs?

---

## 3. Constructor and Its Usage

1. **Basic:** What is the main purpose of a constructor in Java, and why does it have **no return type**?
2. **Basic:** What happens if you do not write any constructor in a class?
3. **Basic:** What is **constructor overloading**? Give a one-line use case.
4. **Intermediate:** Why does the compiler stop generating the default no-arg constructor as soon as you write a parameterized constructor?
5. **Intermediate:** How do you create a **copy constructor** in Java (since Java does not generate one automatically like C++)?
6. **Intermediate:** When would you make a constructor **`private`**? Name two practical use cases.
7. **Intermediate:** What is **constructor chaining**, and how do you avoid infinite recursion between constructors?
8. **Hard:** Why can't a constructor be marked `static`, `final`, or `abstract` in Java?
9. **Hard:** What is the risk of calling an **overridable (non-final, non-private) method** from inside a parent class constructor?
10. **Hard:** In what exact order do static blocks, instance initializer blocks, parent constructors, and child constructors execute when creating a subclass object?

---

## 4. `this` and `super` Keyword (with Examples)

1. **Basic:** What does the **`this`** keyword refer to inside an instance method or constructor?
2. **Basic:** What does the **`super`** keyword refer to inside a subclass?
3. **Basic:** Show a quick 2-line example where `this.field = field;` resolves parameter shadowing.
4. **Intermediate:** How do you use `this(...)` to call another constructor in the **same** class, and where must it be placed?
5. **Intermediate:** How do you use `super(...)` to call a **parent** class constructor, and what happens if you omit it?
6. **Intermediate:** Why can't you use both `this(...)` and `super(...)` together in the same constructor?
7. **Intermediate:** Give a short example of using `return this;` to enable **method chaining** (fluent API style).
8. **Hard:** If a child class declares a field with the same name as a parent class field (field hiding), how does `super.field` behave compared to `this.field`?
9. **Hard:** Why can't you use `this` or `super` inside a `static` method?
10. **Hard:** How do you pass the current object reference to another method or constructor using `this`? Give a brief scenario (e.g., logging, callbacks, or event listeners).

---

## 5. Exception Handling (Including Custom Exceptions)

1. **Basic:** What is the difference between an **`Error`** and an **`Exception`** in Java's `Throwable` hierarchy?
2. **Basic:** What is the difference between **checked** and **unchecked** exceptions? Give one example of each.
3. **Basic:** Explain the role of `try`, `catch`, and `finally`.
4. **Intermediate:** What is the difference between the **`throw`** and **`throws`** keywords?
5. **Intermediate:** Why must more specific `catch` blocks appear **before** more general ones (e.g., `FileNotFoundException` before `IOException`)?
6. **Intermediate:** How do you create a **custom checked exception** vs. a **custom unchecked exception**?
7. **Intermediate:** Show a minimal custom exception class (e.g., `InsufficientFundsException`) that accepts a message and a custom field like `shortfall`.
8. **Hard:** In a `try-catch-finally` block, what happens if both `try` and `finally` contain a `return` statement or throw an exception?
9. **Hard:** What is **exception chaining** (`new CustomException("msg", cause)`), and why is preserving the original `cause` critical for debugging?
10. **Hard:** How does **try-with-resources** work with `AutoCloseable`, and what happens to suppressed exceptions if both the `try` block and `close()` throw?
