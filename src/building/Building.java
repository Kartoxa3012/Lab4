package building;

import java.util.Objects;

public abstract class Building {
    private String adress;
    private int numberOffloors;
    private BuildingType type;

    public Building(String adress, int numberOffloors, BuildingType type){
        this.adress = adress;
        this.numberOffloors = numberOffloors;
        this.type = type;
    }

    public void setAdress(String adress){
        this.adress = adress;
    }

    @Override
    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Building that = (Building) object;
        return adress == that.adress && numberOffloors == that.numberOffloors && type == that.type;
    }

    @Override
    public  int hashCode(){
        return Objects.hash(adress, numberOffloors, type);
    }

    @Override
    public String toString(){
        return "Building{" +
                "address=" + adress +
                ", numberOfFloors=" + numberOffloors +
                ", type=" + type + "}";
    }
}
