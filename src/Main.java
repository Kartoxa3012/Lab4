import building.BuildingType;
import building.PoliceStation;
import building.RoomType;
import building.TakelageRoom;
import entity.*;
import object.Potato;
import object.Shelf;
import object.Stove;
import object.StoveDoor;

public class Main {
    public static void main(String[] args) {
        Shorty коротышка1 = new Shorty("Олег", 12, 53, Mood.CALM, Gender.MALE);
        Cooker коротышка2 = new Cooker("Вася", 16, 56,Mood.HAPPY,Gender.MALE);
        StoryTeller коротышка3 = new StoryTeller("Петя", 13, 59,Mood.CALM,Gender.MALE);
        Shorty коротышка4 = new Shorty("Саня", 18, 63,Mood.SAD,Gender.MALE);
        PoliceStation Барвиха_Северное = new PoliceStation("Москва", 1, BuildingType.POLICE_STATION);
        TakelageRoom такелажка = new TakelageRoom("каталажка", 12, RoomType.TAKELAGE);
        Stove печь = new Stove(180);
        StoveDoor дверьПечи = new StoveDoor();
        Shelf шкаф = new Shelf(1);
        Барвиха_Северное.addRoom(такелажка);
        такелажка.addStoveToRoom(печь);
        такелажка.addShelfToRoom(шкаф);

        такелажка.addShortyToRoom(коротышка1);
        шкаф.addShortyToShelf(коротышка1);

        такелажка.addShortyToRoom(коротышка2);
        шкаф.addShortyToShelf(коротышка2);

        такелажка.addShortyToRoom(коротышка3);
        шкаф.addShortyToShelf(коротышка3);

        такелажка.addShortyToRoom(коротышка4);
        шкаф.addShortyToShelf(коротышка4);

        Potato картошка = new Potato(153, false, 25);
        шкаф.addPotatoToShelf(картошка);

        коротышка2.bakePotato(коротышка2, картошка, печь, шкаф, дверьПечи);
        коротышка3.tellStory(коротышка3);
        коротышка1.interact(коротышка1);
        коротышка4.interact(коротышка4);
    }
}