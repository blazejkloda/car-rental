package com.carrental.car_rental;

public class Car {
    private String brand;
    private String model;
    private int pricePerDay;

    public Car(String brand, String model, int pricePerDay){
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
    }

    public String getBrand(){
        return brand;
    }
    public String getModel(){
        return model;
    }
    public int getPricePerDay(){
        return pricePerDay;
    }

    public void setPricePerDay(int pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
}
