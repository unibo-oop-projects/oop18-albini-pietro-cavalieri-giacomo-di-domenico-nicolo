package todo.drawables.level.ui;

import java.util.List;

import todo.vm.instructions.Instruction;

public interface InstructionActorFactory<I extends InstructionActor> {
    I fromInstruction(Class<? extends Instruction> instruction);

    List<I> getAll();
}
