package com.interfaces;

public class Main {
    public static void main(String[] args) {

        Rabbit rabbit = new Rabbit();
        rabbit.flee();

        Hawk hawk = new Hawk();
        hawk.hunt();

        // Implements two parents or classes
        Fish fish = new Fish();
        fish.flee();
        fish.hunt();
    }
}
