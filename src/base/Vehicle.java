package base;

public abstract class Vehicle {
    private String brand;
    private int modelYear;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getModelYear() {
        return modelYear;
    }

    public void setModelYear(int modelYear) {
        this.modelYear = modelYear;
    }

    public abstract void fuelEfficiency();

    public void startEngine(){
        System.out.println(brand + " - Engine is starting");
    }


}
