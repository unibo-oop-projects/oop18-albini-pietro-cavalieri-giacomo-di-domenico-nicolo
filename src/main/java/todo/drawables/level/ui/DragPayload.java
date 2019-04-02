package todo.drawables.level.ui;

import java.util.Objects;
import java.util.Optional;

import todo.vm.instructions.Instruction;

class DragPayload {
    private final Optional<ProgramInstructionActor> programActor;
    private final Class<? extends Instruction> instructionClass;

    public DragPayload(final Class<? extends Instruction> instructionClass,
            final Optional<ProgramInstructionActor> programActor) {
        this.programActor = Objects.requireNonNull(programActor);
        this.instructionClass = Objects.requireNonNull(instructionClass);
    }

    public Optional<ProgramInstructionActor> getProgramActor() {
        return this.programActor;
    }

    public Class<? extends Instruction> getInstructionClass() {
        return this.instructionClass;
    }
}
