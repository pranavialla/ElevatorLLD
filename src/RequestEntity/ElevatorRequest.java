package RequestEntity;

import Model.Enum.Direction;

public class ElevatorRequest {
    public final String id;
    public final Direction direction;
    public final int fromFloor;
    public ElevatorRequest(String id, Direction direction, int fromFloor) {
        this.id = id;
        this.direction = direction;
        this.fromFloor = fromFloor;
    }

}
