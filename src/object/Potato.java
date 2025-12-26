package object;



import java.util.Objects;

public class Potato {
    public double temp;
    private int weight;
    public boolean potatoDone;
    public Potato(int weight, boolean potatoDone, double temp){
        this.weight = weight;
        this.potatoDone = potatoDone;
        this.temp = temp;
    }

    public int getWeight(Potato potato){
        return potato.weight;
    }

    public boolean isCooked(Potato potato){
        System.out.println("картошка весом " + potato.weight + " грамм приготовилась");
        System.out.println();
        return true;
    }

    public void setRandomTemp(){
        this.temp = Math.random()*25+90;
    }

    @Override
    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Potato that = (Potato) object;
        return temp == that.temp && weight == that.weight && potatoDone == that.potatoDone;
    }

    @Override
    public  int hashCode(){
        return Objects.hash(temp, weight, potatoDone);
    }

    @Override
    public String toString(){
        return "Potato{" +
                "temp=" + temp +
                ", weight=" + weight +
                ", potatoDone=" + potatoDone + "}";
    }

}
