package todo.drawables.level.ui;

import java.util.Set;

import todo.vm.instructions.Instruction;

/**
 * This factory is used to produce {@link ProgramInstructionActor} from a
 * specific instance of instruction.
 */
public interface ProgramInstructionActorFactory {
    /**
     * Create a {@link ProgramInstructionActor}, given the instruction instance.
     *
     * @param instruction is the instruction to be matched to the actor
     * @return a {@link ProgramInstructionActor} that represents the instruction
     */
    ProgramInstructionActor fromInstruction(Instruction instruction);

    /**
     * @return the set of supported instruction classes by the factory
     */
    Set<Class<? extends Instruction>> getSupportedInstructionClasses();

    /**
     * Reset the labels table.
     */
    void reset();
}
