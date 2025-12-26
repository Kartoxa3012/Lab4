package building;

import java.util.ArrayList;
import java.util.Objects;

public abstract class Room {
    private String roomName;
    private int capacity;
    private RoomType type;

    private ArrayList<Objects> shorty = new ArrayList<>();

    public Room(String roomName, int capacity, RoomType type){
        this.capacity = capacity;
        this.roomName = roomName;
        this.type = type;
    }

    @Override
    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Room that = (Room) object;
        return capacity == that.capacity && roomName == that.roomName && type == that.type;
    }

    @Override
    public  int hashCode(){
        return Objects.hash(capacity, roomName, type);
    }

    @Override
    public String toString(){
        return "Room{" +
                "roomName=" + roomName +
                ", capacity" + capacity +
                ", type=" + type + "}";
    }
}
