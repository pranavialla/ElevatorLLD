package Manager.ElevatorSelection;

import RequestEntity.ElevatorRequest;
import Service.ElevatorService;

public abstract class ElevatorSelectionStrategy {
    ElevatorService elevatorService;
    public abstract String choose(ElevatorRequest elevatorRequest);
}
