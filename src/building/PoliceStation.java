package building;

import java.util.ArrayList;
import java.util.Objects;

public final class PoliceStation extends Building {

    private ArrayList<Room> rooms = new ArrayList<>();

    public PoliceStation(String adress, int numberOffloors, BuildingType type){
        super(adress, numberOffloors, type);
    }

    public void addRoom(Room room){
        rooms.add(room);
    }

}
