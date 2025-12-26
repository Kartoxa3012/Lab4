package object;

import entity.Shorty;

import java.util.ArrayList;
import java.util.Objects;

public class Shelf {
    private int number;
    private ArrayList<Shorty>shorties = new ArrayList<>();
    private ArrayList<Potato>potatoes = new ArrayList<>();
    public boolean isEmpty = true;

    public Shelf(int number){
        this.number = number;

    }

    public void addShortyToShelf(Shorty shorty){
        shorties.add(shorty);
        System.out.println("коротышка " + shorty.getName(shorty) + " сел на полку шкафа");
        System.out.println();
    }

    public void removePotatoFromShelf(Potato potato){
        potatoes.remove(potato);
        System.out.println("картошка взята с полки шкафа");
        System.out.println();
    }

    public void addPotatoToShelf(Potato potato){
        potatoes.add(potato);
        System.out.println("картошка добавлена на полку шкафа");
        System.out.println();
    }

    public void removeShortyFromShelf(Shorty shorty){
        shorties.remove(shorty);
        System.out.println("коротышка " + shorty.getName(shorty) + " слез со шкафа");
        System.out.println();
    }

    @Override
    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Shelf that = (Shelf) object;
        return number == that.number && shorties == that.shorties && isEmpty == that.isEmpty;
    }

    @Override
    public  int hashCode(){
        return Objects.hash(number, shorties, isEmpty);
    }

    @Override
    public String toString(){
        return "Shelf{" +
                "number=" + number +
                ", shorties=" + shorties +
                ", isEmpty=" + isEmpty + "}";
    }
}
