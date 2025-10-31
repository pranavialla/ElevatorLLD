package Manager;

import Manager.ElevatorSelection.ElevatorSelectionStrategy;
import RequestEntity.ElevatorRequest;
import Service.ElevatorService;

class ElevatorManager{
    private final ElevatorService elevatorService;
    private ElevatorSelectionStrategy elevatorSelectionStrategy;
    
    ElevatorManager(ElevatorService elevatorService, ElevatorSelectionStrategy elevatorSelectionStrategy ){
        this.elevatorService = elevatorService;
        this.elevatorSelectionStrategy = elevatorSelectionStrategy;
    }

    boolean request(ElevatorRequest elevatorRequest){
        String elevatorToPickUP =  elevatorSelectionStrategy.choose(elevatorRequest);
        elevatorService.addPickUpFloor(elevatorToPickUP, elevatorRequest.fromFloor);
    }

    public ElevatorSelectionStrategy getElevatorSelectionStrategy() {
        return elevatorSelectionStrategy;
    }
    public void setElevatorSelectionStrategy(ElevatorSelectionStrategy elevatorSelectionStrategy) {
        this.elevatorSelectionStrategy = elevatorSelectionStrategy;
    }

}