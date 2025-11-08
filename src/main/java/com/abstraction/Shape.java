package com.abstraction;

public abstract class Shape { // kono shape objects create kora jabenah!
    abstract double area(); // abstract classes can have abstract methods and concrete methods

    void display() { // concrete method
        System.out.println("This is a shape");
    }
}
