package org.necycodes;

import java.math.BigDecimal;


public class Main {

    public static void main(String[] args) {
        Car car = new Car("red", "Camry", BigDecimal.valueOf(10000000));
        System.out.println("The new " + car.color + " " + car.name + " " + "is worth " + car.price + " Naira.");
    }
}