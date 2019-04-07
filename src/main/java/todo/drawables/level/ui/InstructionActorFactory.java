package todo.drawables.level.ui;

import java.util.List;

import todo.vm.instructions.Instruction;

public interface InstructionActorFactory {
    InstructionActor fromInstructionClass(Class<? extends Instruction> instructionClass);

    List<InstructionActor> getAll();
}
