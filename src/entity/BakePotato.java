package entity;

import object.Potato;
import object.Shelf;
import object.Stove;
import object.StoveDoor;

public interface BakePotato {
    public void bakePotato(Cooker cooker, Potato potato, Stove stove, Shelf shelf, StoveDoor stoveDoor);
    public boolean potatoIsReady();
}
