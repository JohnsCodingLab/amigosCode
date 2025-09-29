package com.johnscodinglab;

import com.johnscodinglab.car.Car;
import com.johnscodinglab.car.CarService;

import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        Car car = new Car(
                "blue",
                true,
                "tesla",
                "model-x");

        CarService carService = new CarService();
        carService.addCar(car);
        System.out.println(Arrays.toString(carService.getCars()));
;    }
}