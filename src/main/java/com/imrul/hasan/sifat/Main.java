package com.imrul.hasan.sifat;

public class Main {
    public static void main(String[] args) {
        Person p1 = new Student(); // Run-time polymorphism, compile time e jane eitar data type person
        Person p2 = new Teacher();
        Person p3 = new Employee();

        System.out.println(p1.getName()); // Prothome compile time e parent class e khujbe
        System.out.println(p2.getName());
        System.out.println(p3.getName());
    }

    public Person getPerson() {
        return new Student(); // Is-A hoite pare
    }
}