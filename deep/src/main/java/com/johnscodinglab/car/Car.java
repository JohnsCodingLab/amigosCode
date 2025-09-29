package com.johnscodinglab.car;

public class Car {
    private String color;
    private boolean isElectric;
    private String brand;
    private String model;

    public Car() {
    }

    public Car(String color, boolean isElectric, String brand, String model) {
        this.color = color;
        this.isElectric = isElectric;
        this.brand = brand;
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isElectric() {
        return isElectric;
    }

    public void setElectric(boolean electric) {
        isElectric = electric;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Car{" +
                "color='" + color + '\'' +
                ", isElectric=" + isElectric +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
