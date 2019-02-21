/**
 *
 */
package todo.level;

import java.util.List;

import todo.vm.instructions.Instruction;

/**
 * This interface models a game's level. It has almost entirely getters for all
 * the level's related informations. In order to build a new Level, it contains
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
    int getRegisterCount();

    /**
     * @return this level's list of allowed instructions
     */
    List<Instruction> getAllowedInstructions();

    /**
     * @return one of this level's solutions, expressed a list of instructions
     */
    List<Instruction> getSolution();
}
