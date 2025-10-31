package Model;

import java.util.UUID;

public class Building {
    public final String id;
    public  int number;
    public  String name;
    public int getNumber() {
        return number;
    }
    public void setNumber(int number) {
        this.number = number;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return new String(id);
    }
    Building(int number, String name){
        this.number = number;
        this.name = name;
        this.id = "BuildingID"+UUID.randomUUID();
    } 
}
