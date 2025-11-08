package com.abstraction;

public class Main {
    public static void main(String[] args) {
//        Shape shape = new Shape(); // Can not do that because of abstract

        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(4, 5);
        Rectangle rectangle = new Rectangle(6,7);

        System.out.println(circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());

        circle.display();
        triangle.display();
        rectangle.display();
    }
}
