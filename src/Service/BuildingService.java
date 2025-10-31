package Service;

import java.util.HashMap;
import java.util.Map;

import Model.Building;
import Service.Exceptions.EntryExistsException;
import Service.Exceptions.InValidInputException;

public class BuildingService {
   private   Map<String, Building> buildingRepo ;
   BuildingService(){
        buildingRepo = new HashMap<>();
   }

   Building getBuildind(String id) throws InValidInputException{
        if(!buildingRepo.containsKey(id)) {
            throw new InValidInputException("Building doesn't Exist");
        }
        return buildingRepo.get(id);
   }

   boolean addBuilding(Building building) throws EntryExistsException{
        if(buildingRepo.containsKey(building.id)) throw new EntryExistsException("this BuildingId already Exist");
        buildingRepo.put(building.id, building);
        return true;
   }

    Building getBuilding(String id) throws EntryExistsException{
        if(!buildingRepo.containsKey(id)) throw new InValidInputException(" BuildingId doesn't Exist");
        return buildingRepo.get(id);
   }

    boolean delete(String id) throws InValidInputException{
        if(!buildingRepo.containsKey(id)) throw new InValidInputException(" BuildingId already Exist");
        buildingRepo.remove(id);
        return true;
   }



}
