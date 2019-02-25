
package todo.level;

import todo.vm.Value;
import todo.vm.instructions.Instruction;

/**
 * This interface models a factory to create {@link LevelImpl}. It is used
 * because creating a {@link Level} is a challenging issue, with many parameters
 * and variables. It has methods to add instructions to the level's list of
 * allowed instructions/solution, or to set the memory addresses values. It is
 * similar to a Builder Pattern without the need for a huge {@link LevelImpl}
 * class.
 */
public interface LevelFactory {
    /**
     * @param instruction class of the instruction to be added to the allowed list
     * @return this LevelFactory
     */
    LevelFactory addAllowedInstruction(Class<? extends Instruction> instruction);

    /**
     * @param instruction instruction to be added to the solution
     * @return this LevelFactory
     */
    LevelFactory addToSolution(Instruction instruction);

    /**
     * @param value the Value to be added
     * @param index where to put the Value
     * @return this LevelFactory
     */
    LevelFactory addValueToAddress(Value value, int index);

    /**
     * @return a {@link LevelImpl} with the specified characteristics
     */
    Level build();
}
