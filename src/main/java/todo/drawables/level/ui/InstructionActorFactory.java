package todo.drawables.level.ui;

import java.util.List;

import todo.vm.instructions.Instruction;

/**
 * This interface represents a factory that creates {@link InstructionActor}
 * given its corresponding instruction class.
 *
 * @param <I> is the type of {@link InstructionActor} to be created
 */
public interface InstructionActorFactory<I extends InstructionActor> {
    /**
     * Get a group of linked instructions.
     *
     * @param instruction is the instruction class associated to the desired button
     * @return a list that contains the instruction actors in the group
     */
    List<I> fromInstruction(Class<? extends Instruction> instruction);
}
