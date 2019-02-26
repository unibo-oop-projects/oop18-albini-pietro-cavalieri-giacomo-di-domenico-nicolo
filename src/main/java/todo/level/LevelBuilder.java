
package todo.level;

import todo.vm.Value;
import todo.vm.instructions.Instruction;

/**
 * This interface models a builder to create {@link Level}. It is used because
 * creating a {@link Level} is a challenging issue, with many parameters and
 * variables. It has methods to add instructions to the level's list of allowed
 * instructions/solution, or to set the memory addresses values.
 */
public interface LevelBuilder {
    /**
     * @param instruction class of the instruction to be added to the allowed list
     * @return this {@link LevelBuilder}
     */
    LevelBuilder addAllowedInstruction(Class<? extends Instruction> instruction);

    /**
     * @param instruction instruction to be added to the solution
     * @return this {@link LevelBuilder}
     */
    LevelBuilder addToSolution(Instruction instruction);

    /**
     * @param value the Value to be added
     * @param index where to put the Value
     * @return this {@link LevelBuilder}
     */
    LevelBuilder addValueToAddress(Value value, int index);

    /**
     * @return a {@link Level} with the specified characteristics
     */
    Level build();
}
