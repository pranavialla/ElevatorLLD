package Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import Model.Elevator;
import Model.Enum.Status;
import RequestEntity.ElevatorRequest;
import RequestEntity.FloorSelectionRequest;
import Service.Exceptions.EntryExistsException;
import Service.Exceptions.InValidInputException;

public class ElevatorService {
    private   Map<String, Elevator> elevatorRepo ;
    private Set<Integer> nextPickUpFloors; 
    private Set<Integer> nextDropFloors; 
    private FloorService floorService;
    
    ElevatorService(){
            elevatorRepo = new HashMap<>();
            this.nextPickUpFloors = new TreeSet<>(( a,  b)->
                                                Integer.compare(a, b));
            this.nextDropFloors = new TreeSet<>(( a,  b)->
                                               Integer.compare(a, b));
    }
    Elevator getBuildind(String id) throws InValidInputException{
        if(!elevatorRepo.containsKey(id)) {
            throw new InValidInputException("Elevator doesn't Exist");
        }
        return elevatorRepo.get(id);
   }

   boolean addElevator(Elevator Elevator) throws EntryExistsException{
        if(elevatorRepo.containsKey(Elevator.getId())) throw new EntryExistsException("this floorId already Exist");
        elevatorRepo.put(Elevator.getId(), Elevator);
        return true;
   }

    Elevator getElevator(String id) throws EntryExistsException{
        if(!elevatorRepo.containsKey(id)) throw new InValidInputException(" floorId doesn't Exist");
        return elevatorRepo.get(id);
   }

    boolean delete(String id) throws InValidInputException{
        if(!elevatorRepo.containsKey(id)) throw new InValidInputException(" floorId already Exist");
        elevatorRepo.remove(id);
        return true;
   }

   boolean addPickUpFloor(String elevatorId, int fromFloor){
       nextPickUpFloors.add(fromFloor);
        return true;
   }

   boolean addDropFloor(String elevatorId, int toFloor){
       nextDropFloors.add(toFloor);
        return true;
   }

   int getnextFloorToGo(String id){
        Elevator elevator = elevatorRepo.get(id);
        int curFloor = elevator.getCurFloor();
        if(elevator.getStatus()==Status.IDLE){
            if(curFloor)
            if(nextPickUpFloors.get(0))
        }
        else{

        }
   }
}
