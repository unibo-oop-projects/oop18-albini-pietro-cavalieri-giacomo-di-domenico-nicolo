package todo.drawables.level.ui;

import java.util.List;
import java.util.Set;

import todo.vm.instructions.Instruction;

public interface ProgramInstructionActorFactory {
    List<ProgramInstructionActor> fromInstruction(Instruction instruction);

    Set<Class<? extends Instruction>> getSupportedInstructionClasses();
}
