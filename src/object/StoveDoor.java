package object;

import entity.Cooker;

import java.util.Objects;

public class StoveDoor {
    public void open(Cooker cooker){
        System.out.println("коротышка " + cooker.getName(cooker) + " открыл дверь печи");
        System.out.println();
        isOpen = true;
    }
    public void close(Cooker cooker){
        System.out.println("коротышка " + cooker.getName(cooker) + " закрыл дверь печи");
        System.out.println();
        isOpen = false;
    }
    public boolean isOpen;
    @Override
    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        StoveDoor that = (StoveDoor) object;
        return isOpen == that.isOpen;
    }

    @Override
    public  int hashCode(){
        return Objects.hash(isOpen);
    }

    @Override
    public String toString(){
        return "StoveDoor{" +
                "isOpen=" + isOpen + "}";
    }
}
