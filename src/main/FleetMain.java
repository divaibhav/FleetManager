package main;

import base.Vehicle;
import derived.Bike;
import derived.Car;

public class FleetMain {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bike = new Bike();

        car.setBrand("Maruti");
        car.setModelYear(2025);

        bike.setBrand("Yamaha");
        bike.setModelYear(2025);

        car.startEngine();
        bike.startEngine();
        car.fuelEfficiency();
        bike.fuelEfficiency();

        Car verna = new Car();
        verna.setBrand("Hyundai");
        verna.setModelYear(2022);
        verna.startEngine();
        verna.fuelEfficiency();
    }
}
