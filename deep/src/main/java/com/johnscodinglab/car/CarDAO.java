package com.johnscodinglab.car;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class CarDAO {
    private static Car[] cars;
    private static int nextAvailableSlot = 0;

    public static final int CAPACITY = 2;

    static {
        cars = new Car[CAPACITY];
    }

    public void saveCar(Car car) {
        if (nextAvailableSlot + 1 >= CAPACITY) {
            // do something
            System.out.println("Not enough space available");
        }
        cars[nextAvailableSlot] = car;
        File file = createFile();
        writeToFile(file);
    }

    public Car[] selectAllCars() {
        return cars;
    }

    private File createFile() {
        try {
            File file = new File("src/data.txt");
            if (!file.exists()) {
                file.createNewFile();
            } else {
                System.out.println("File already exists");
            }
            return file;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw new IllegalStateException();
        }
    }

    private void writeToFile(File file) {
        try (FileWriter filewriter = new FileWriter(file, true);
             PrintWriter printWriter = new PrintWriter(filewriter);) {
            if (cars[nextAvailableSlot] != null) {
                printWriter.println(cars[nextAvailableSlot].toString());
                ++nextAvailableSlot;
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
