package todo.rooms;

import java.util.Optional;

import todo.entities.level.Floor;
import todo.entities.level.InputBelt;
import todo.entities.level.MemoryArea;
import todo.entities.level.OutputBelt;
import todo.entities.level.Player;

public interface Room {
    Floor getFloor();

    InputBelt getInputBelt();

    OutputBelt getOutputBelt();

    Optional<MemoryArea> getMemoryArea();

    Player getPlayer();
}
