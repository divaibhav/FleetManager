package derived;

import base.Vehicle;

public class Bike extends Vehicle {

    @Override
    public void fuelEfficiency() {
        System.out.println(getBrand() +" fuel efficiency is better for model " + getModelYear());
    }
}
