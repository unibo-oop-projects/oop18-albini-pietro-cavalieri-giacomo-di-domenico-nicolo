package todo.level;

import java.util.List;
import java.util.Set;

import todo.vm.Value;
import todo.vm.instructions.Instruction;

/**
 * This interface models a game's level. It has almost entirely getters for all
 * the level-related informations. In order to build a new Level, it contains
 * the Builder static inner class.
 */
public interface Level {
    /**
     * @return the level's title
     */
    String getTitle();

    /**
     * @return the level's progressive number, useful for the menu view
     */
    int getNumber();

    /**
     * @return this level's number of available registers
     */
    int getMemoryAddressCount();

    /**
     * @param index the memory address' index to get the Value from
     * @return the memory address' Value
     */
    Value getMemoryAddressValue(int index);

    /**
     * @return this level's list of allowed instructions
     */
    Set<Instruction> getAllowedInstructions();

    /**
     * @return this level's solutions, expressed by a list of instructions
     */
    List<Instruction> getSolution();
}
