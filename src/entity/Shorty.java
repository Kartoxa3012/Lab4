package entity;

import object.Potato;
import object.Shelf;
import object.Stove;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Shorty extends Person {

    public Shorty(String name, double weight, int height, Mood mood, Gender gender) {
        super(name, weight, height, mood, gender);
    }


    @Override
    public void interact(Shorty shorty) {
        String[] activity = {" штопает одежду", " играет в расшибалочку", " занимается своими делами"};
        Random random = new Random();

        int randomIndex = random.nextInt(activity.length);

        System.out.println("коротышка " + shorty.getName(shorty) + activity[randomIndex]);
        System.out.println();
    }

}
