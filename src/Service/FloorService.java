package Service;

import java.util.HashMap;
import java.util.Map;

import Model.Floor;
import Model.Floor;
import Service.Exceptions.EntryExistsException;
import Service.Exceptions.InValidInputException;

public class FloorService {
    private   Map<String, Floor> floorRepo ;
    FloorService(){
            floorRepo = new HashMap<>();
    }
    Floor getBuildind(String id) throws InValidInputException{
        if(!floorRepo.containsKey(id)) {
            throw new InValidInputException("Floor doesn't Exist");
        }
        return floorRepo.get(id);
   }

   int getFloorNumber(String floorid){
    return floorRepo.get(floorid).getNumber();
   }

   boolean addFloor(Floor Floor) throws EntryExistsException{
        if(floorRepo.containsKey(Floor.id)) throw new EntryExistsException("this floorId already Exist");
        floorRepo.put(Floor.id, Floor);
        return true;
   }

    Floor getFloor(String id) throws EntryExistsException{
        if(!floorRepo.containsKey(id)) throw new InValidInputException(" floorId doesn't Exist");
        return floorRepo.get(id);
   }

    boolean delete(String id) throws InValidInputException{
        if(!floorRepo.containsKey(id)) throw new InValidInputException(" floorId already Exist");
        floorRepo.remove(id);
        return true;
   }

}
