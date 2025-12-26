package entity;

import object.*;

import java.util.ArrayList;

public class Cooker extends Shorty implements BakePotato{

    public Cooker(String name, double weight, int height, Mood mood, Gender gender) {
        super(name, weight, height, mood, gender);
    }

    @Override
    public void bakePotato(Cooker cooker, Potato potato, Stove stove, Shelf shelf, StoveDoor stoveDoor) {
        shelf.removeShortyFromShelf(cooker);
        stove.addItem(potato,cooker,shelf,stoveDoor);
    }

    @Override
    public boolean potatoIsReady() {
        return false;
    }
}
