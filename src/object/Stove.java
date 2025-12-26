package object;

import entity.Cooker;
import entity.Shorty;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class Stove {
    private int temp;
    private ArrayList<Potato> items = new ArrayList<>();
    public Stove(int temp){
        this.temp = temp;
    }

    public void addItem(Potato potato, Cooker cooker, Shelf shelf, StoveDoor stoveDoor) throws PotatoTooHotExeption {
        shelf.removePotatoFromShelf(potato);
        stoveDoor.open(cooker);
        items.add(potato);
        System.out.println();
        System.out.println("коротышка " + cooker.getName(cooker) + " положил картошку весом " + potato.getWeight(potato) + " грамм в печь");
        System.out.println();
        stoveDoor.close(cooker);
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);

        executor.schedule(() -> {

            stoveDoor.open(cooker);
            items.remove(potato);
            System.out.println("коротышка " + cooker.getName(cooker) + " достал из печи картошку весом " + potato.getWeight(potato) + " грамм");
            System.out.println();
            potato.setRandomTemp();
            stoveDoor.close(cooker);

            try {
                tempCheck(potato.temp, potato, shelf);
            } catch (PotatoTooHotExeption e) {
                System.out.println(e.getMessage());
            }

            shelf.addShortyToShelf(cooker);

        }, 5, TimeUnit.SECONDS);

        executor.shutdown();
    }

    private void tempCheck(double temp, Potato potato, Shelf shelf) throws PotatoTooHotExeption{
        if (temp > 100) {
            throw new PotatoTooHotExeption(temp);
        }
        potato.potatoDone = potato.isCooked(potato);
        shelf.addPotatoToShelf(potato);
    }

    @Override
    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Stove that = (Stove) object;
        return temp == that.temp && items == that.items;
    }

    @Override
    public  int hashCode(){
        return Objects.hash(temp, items);
    }

    @Override
    public String toString(){
        return "Stove{" +
                "temp=" + temp +
                ", items=" + items + "}";
    }

}
