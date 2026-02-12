# Student Approval Calculation — Pragmatism vs OOP & SOLID

This repository is an educational exercise that explores **two radically different approaches** to solving the same problem:  
calculating whether a student is approved or failed in an academic course.

The goal is not to build a production-ready system, but to **contrast design choices**, trade-offs, and long-term consequences of each approach.

The exercise is split into two parts:

- **Part 1 — Non-OOP / Non-SOLID (Pragmatic Approach)**
- **Part 2 — OOP + SOLID (Architectural Approach)**

Both implementations evolve through the *same functional requirements*, allowing a direct comparison.

---

## Problem Domain

The system determines whether a student is approved based on:

- Three regular exams
- Optional recovery exam (replaces the lowest grade)
- Optional final exam
- Activities per exam (simple or weighted average)
- Attendance (minimum 75%)
- Different approval thresholds depending on the scenario
- Detailed result reporting (how the student was approved or failed)

---

## Part 1 — Direct, Pragmatic Implementation

This version focuses on **solving the problem as directly as possible**:

- Single class with a growing method
- Primitive types (`double`, `int`, arrays)
- Conditional logic (`if`, `Math.min`, nested branches)
- Return values evolving from `boolean` to magic `int` codes
- No domain modeling
- No abstractions
- No SOLID principles

### Characteristics

- Fast to implement
- Easy to start
- High coupling
- Low semantic clarity
- Increasing cognitive load
- Fragile to change
- Business rules hidden in conditionals

This approach mirrors what often happens under real-world pressure:
*“Move the card to DONE.”*

---

## Part 2 — Object-Oriented Design with SOLID

This version solves the **exact same requirements**, but with a focus on:

- Explicit domain modeling
- Single Responsibility Principle
- Open/Closed Principle
- Dependency Inversion
- Interface Segregation
- Composition over conditionals
- Extensibility through policies and resolvers

### Core Concepts Introduced

- Value objects (`Grade`, `Activity`)
- Domain aggregates (`Grades`)
- Calculation policies
- Approval policies
- Result evaluation policies
- Frequency policies
- Service as an orchestrator
- Java `ServiceLoader` for extensibility
- Explicit result semantics via enums

### Characteristics

- More verbose
- Higher upfront cost
- Clear responsibilities
- Explicit business rules
- Highly testable units
- Safe evolution
- Changes implemented via extension, not modification

---

## Key Takeaway

This repository is **not about choosing one approach as universally “better”**.

It is about understanding:

- When simplicity is enough
- When architecture becomes necessary
- How technical debt accumulates
- How design choices affect long-term maintainability
- Why semantics matter more than mechanics

> The question is not *“Does it work?”*  
> The question is *“Would you like to maintain this code for the next five years?”*

---

## Purpose

This project is intended for:

- Software engineers
- Students
- Technical discussions
- Code reviews
- Architecture learning
- Teaching OOP and SOLID with a concrete, realistic example

---

## Related Articles

- **Part 1:** Provas, Recuperação, Final… non-OOP & non-SOLID  
- **Part 2:** Provas, Recuperação, Final… OOP & SOLID  

(Links intentionally omitted here — see repository documentation or blog.)

---

## License

Educational use. Feel free to study, fork, adapt, and discuss.
