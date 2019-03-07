package todo.level;

import java.util.List;
import java.util.Set;

import todo.utils.Identifiable;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

/**
 * This interface models a game's level. It has almost entirely getters for all
 * the level-related informations.
 */
public interface Level extends Identifiable {
    /**
     * @return the level's title
     */
    String getTitle();

    /**
     * @return the list of memory addresses' values
     */
    List<Value> getMemoryAddresses();

    /**
     * @return this level's list of allowed instructions
     */
    Set<Class<? extends Instruction>> getAllowedInstructions();

    /**
     * @return this level's solutions, expressed by a list of instructions
     */
    List<Instruction> getSolution();

    /**
     * @param limit the number of series of inputs requested
     * @return a new list of inputs for this specific level
     */
    List<Value> getInput(int limit);
}
