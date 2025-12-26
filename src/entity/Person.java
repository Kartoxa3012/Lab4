package entity;

import building.Building;

import java.util.ArrayList;
import java.util.Objects;

public abstract class Person {
    String name;
    private int age;
    private double weight;
    private int height;
    private Mood mood;
    private Gender gender;
    public Person(String name, double weight, int height, Mood mood, Gender gender){
        this.age = age;
        this.name = name;
        this.weight = weight;
        this.height = height;
        this.mood = mood;
        this.gender = gender;
    }

    public String getName(Person person){
        return name;
    }

    public Mood getMood(Person person){
        return mood;
    }

    public abstract void interact(Shorty shorty);

    @Override
    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Person that = (Person) object;
        return name == that.name && age == that.age && weight == that.weight && height == that.height && mood == that.mood && gender == that.gender;
    }

    @Override
    public  int hashCode(){
        return Objects.hash(name, age, weight, height, mood, gender);
    }

    @Override
    public String toString(){
        return "Person{" +
                "name=" + name +
                ", age=" + age +
                ", weight=" + weight +
                ", height=" + height +
                ", mood=" + mood +
                ", gender=" + gender + "}";
    }


}
