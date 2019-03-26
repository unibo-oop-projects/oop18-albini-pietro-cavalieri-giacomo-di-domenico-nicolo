package todo.rooms;

import java.util.Optional;

import todo.entities.level.Floor;
import todo.entities.level.InputBelt;
import todo.entities.level.MemoryArea;
import todo.entities.level.OutputBelt;
import todo.entities.level.Player;

/**
 * This interface represents a room, which is merely a container for the two
 * belts, the floor, the memory area, and the player.
 */
public interface Room {
    /**
     * @return the floor
     */
    Floor getFloor();

    /**
     * @return the input belt
     */
    InputBelt getInputBelt();

    /**
     * @return the output belt
     */
    OutputBelt getOutputBelt();

    /**
     * @return the memory area
     */
    Optional<MemoryArea> getMemoryArea();

    /**
     * @return the player
     */
    Player getPlayer();
}
