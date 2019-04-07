package todo.drawables.level.ui;

import java.util.List;
import java.util.Set;

import todo.vm.instructions.Instruction;

/**
 * This factory is used to produce {@link ProgramInstructionActor} from a
 * specific instance of instruction.
 */
public interface ProgramInstructionActorFactory {
    /**
     * Create a group of {@link ProgramInstructionActor}, given the instruction
     * instance.
     * 
     * @param instruction is the instruction to be matched to the actor
     * @return a list of {@link ProgramInstructionActor} that belong to the same
     *         group
     */
    List<ProgramInstructionActor> fromInstruction(Instruction instruction);

    /**
     * @return the set of supported instruction classes by the factory
     */
    Set<Class<? extends Instruction>> getSupportedInstructionClasses();
}
