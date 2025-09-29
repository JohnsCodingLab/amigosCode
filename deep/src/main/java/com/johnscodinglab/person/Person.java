package com.johnscodinglab.person;

import com.johnscodinglab.car.Car;
import com.johnscodinglab.cat.Cat;

import java.util.Arrays;
import java.util.Objects;

public class Person {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private int age;
    private Car[] cars;
    private Cat[] cat;


    public Person() {
    }

    public Person(String firstName, String lastName, String email, String phone, int age, Car[] car, Cat[] cat) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.cars = car;
        this.cat = cat;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Car[] getCars() {
        return cars;
    }

    public void setCars(Car[] cars) {
        this.cars = cars;
    }

    public Cat[] getCat() {
        return cat;
    }

    public void setCat(Cat[] cat) {
        this.cat = cat;
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", age=" + age +
                ", car=" + Arrays.toString(cars) +
                ", cat=" + Arrays.toString(cat) +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(firstName, person.firstName) && Objects.equals(lastName, person.lastName) && Objects.equals(email, person.email) && Objects.equals(phone, person.phone) && Objects.deepEquals(cars, person.cars) && Objects.deepEquals(cat, person.cat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, email, phone, age, Arrays.hashCode(cars), Arrays.hashCode(cat));
    }
}
