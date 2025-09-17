package derived;

import base.Vehicle;

public class Car extends Vehicle {
    @Override
    public void fuelEfficiency(){
        System.out.println(getBrand() +" fuel efficiency is good for model " + getModelYear());
    }
}
