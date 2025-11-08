package com.polymorphism;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();

//        car.go();
//        bike.go();
//        boat.go();

//        Car[] cars = {car, bike, boat}; // can not work for bike, boat

        Vehicle[] vehicles = {car, bike, boat}; // all are vehicles so okay. upcasting

        for (Vehicle vehicle: vehicles) {
            vehicle.go();
        }

        // Polymorphism can be achieved too via interfaces!

    }
}
