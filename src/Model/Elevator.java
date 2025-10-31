package Model;

import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;

import Model.Enum.Direction;
import Model.Enum.Status;
import RequestEntity.ElevatorRequest;
import RequestEntity.FloorSelectionRequest;

public class Elevator {
    private final String id;
    private  int number;
    private  String name;
    private int maxFloor;
    private int minFloor;
    private int curFloor;
    private Status status;
    private Direction direction;

    public Elevator(int number, String name, int maxFloor, int minFloor, Status status) {
        this.id = "ElevatorID-"+UUID.randomUUID();
        this.number = number;
        this.name = name;
        this.maxFloor = maxFloor;
        this.minFloor = minFloor;
        this.curFloor = 0;
        this.status = status;
        this.direction = Direction.UP;
        
    }

    public int getMaxFloor() {
        return maxFloor;
    }
    public void setMaxFloor(int maxFloor) {
        this.maxFloor = maxFloor;
    }
    public int getMinFloor() {
        return minFloor;
    }
    public void setMinFloor(int minFloor) {
        this.minFloor = minFloor;
    }
    public int getCurFloor() {
        return curFloor;
    }
    public void setCurFloor(int curFloor) {
        this.curFloor = curFloor;
    }
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
    public Direction getDirection() {
        return direction;
    }
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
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


    
}
