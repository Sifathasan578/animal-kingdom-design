# 🦁 Animal Kingdom Design

A simple **Java OOP project** that demonstrates abstraction, inheritance, interfaces, and polymorphism through an imaginary **Animal Kingdom** on a fictional planet named *Haifa*.

This project categorizes animals into **Mammals, Reptiles, and Fish**, each with their own unique characteristics and shared behaviors.

---

## 🧠 Concepts Demonstrated

* **Abstraction** (via abstract classes and methods)
* **Inheritance** (hierarchical relationships)
* **Interfaces** (`Walkable`, `Swimmable`)
* **Polymorphism** (array iteration using parent references)
* **Encapsulation** (private fields with getters)
* **Method Overriding**

---

## 🐾 Class Hierarchy Overview

```
Animal (abstract)
│
├── Mammal (abstract, implements Walkable)
│   ├── Cow
│   └── Camel
│
├── Reptile (abstract, implements Walkable, Swimmable)
│   ├── Turtle
│   └── Crocodile
│
└── Fish (abstract, implements Swimmable)
    ├── Shark
    └── Tuna
```

### Interfaces

* **Walkable** → method: `walk()`
* **Swimmable** → method: `swim()`

---

## ⚙️ Project Structure

```
assignment/
│
├── Main.java
├── Animal.java
├── Mammal.java
├── Reptile.java
├── Fish.java
│
├── Cow.java
├── Camel.java
├── Turtle.java
├── Crocodile.java
├── Shark.java
├── Tuna.java
│
├── Walkable.java
└── Swimmable.java
```

---

## 🚀 How It Works

In `Main.java`, we:

1. Create instances of all animal classes.
2. Store them in arrays by category (`Animal[]`, `Mammal[]`, `Reptile[]`, `Fish[]`).
3. Call shared and specific behaviors such as:

   * `breathe()`
   * `growHair()`
   * `buskInSun()`
   * `layEggs()`
   * `walk()` and `swim()` through interface references.

---

## 🧩 Example Output

```
------------------- Breathe Start -------------------
Cow breathing
100.0
Camel breathing
200.0
Turtle breathing
50.0
Crocodile breathing
100.0
Shark breathing
400.0
Tuna breathing
500.0
------------------ Breathe End ---------------------

------------------- Hair Start --------------------
Cow growing hair
Camel growing hair
------------------- Hair End ----------------------

------------------- Bask Start --------------------
Turtle busking in the sun
Crocodile busking in the sun
------------------- Bask End ----------------------

------------------- Eggs Start --------------------
Shark laying eggs
Tuna laying eggs
------------------- Eggs End ----------------------

------------------- Swim Start --------------------
Turtle is swimming
Crocodile is swimming
Shark is swimming
Tuna is swimming
------------------- Swim  End  --------------------

------------------- Walk Start --------------------
Cow is walking
Camel is walking
Turtle is walking
Crocodile is walking
------------------- Walk  End  --------------------
```

---

## 💡 Key Takeaways

* Abstract classes are great for **common base functionality**.
* Interfaces are ideal for **shared behaviors across unrelated classes**.
* Polymorphism allows treating different subclasses **uniformly** via their base type.

---

## 🧰 Tools Used

* **Language:** Java
* **IDE:** IntelliJ IDEA
* **JDK:** 17+ recommended

---

## 📦 How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/<your-username>/animal_kingdom_design.git
   ```
2. Open the project in **IntelliJ IDEA** (or any Java IDE).
3. Run `Main.java`.

---

## 👤 Author

**Imrul Hasan Sifat**
📧 imrulhasansifat@gmail.com
💻 Passionate about Java, OOP, and Software Development.

---
