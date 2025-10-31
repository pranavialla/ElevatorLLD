package RequestEntity;

import Model.Enum.Direction;

public class FloorSelectionRequest {
    public final String id;
    public final int toFloor;
    public FloorSelectionRequest(String id, Direction direction, int toFloor) {
        this.id = id;
        this.toFloor = toFloor;
    }
}