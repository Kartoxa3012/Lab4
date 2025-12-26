package building;

import entity.Shorty;
import object.Shelf;
import object.Stove;

import java.util.ArrayList;

public final class TakelageRoom extends Room {
    public TakelageRoom(String roomName, int capacity, RoomType type) {
        super(roomName, capacity, type);
    }
    private ArrayList<Shorty> shorties = new ArrayList<>();
    private ArrayList<Stove> stoves = new ArrayList<>();
    private ArrayList<Shelf> shelfs = new ArrayList<>();

    public void addShortyToRoom(Shorty shorty){
        shorties.add(shorty);
        System.out.println("коротышка " + shorty.getName(shorty) + " зашел в комнату");
        System.out.println();
    }
    public void addStoveToRoom(Stove stove){
        stoves.add(stove);
    }
    public void addShelfToRoom(Shelf shelf){
        shelfs.add(shelf);
    }

}
