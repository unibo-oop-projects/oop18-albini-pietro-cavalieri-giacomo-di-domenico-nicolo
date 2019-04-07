package todo.drawables.level.ui;

import java.util.Objects;
import java.util.Optional;

import todo.vm.instructions.Instruction;

class DragPayload {
    private final Optional<ProgramInstructionActor> programInstructionActor;
    private final Instruction instruction;

    public DragPayload(final ProgramInstructionActor programInstructionActor) {
        this.programInstructionActor = Optional.of(programInstructionActor);
        this.instruction = programInstructionActor.getInstruction();
    }

    public DragPayload(final Instruction instruction) {
        this.instruction = Objects.requireNonNull(instruction);
        this.programInstructionActor = Optional.empty();
    }

    public Instruction getInstruction() {
        return this.instruction;
    }

    public Optional<ProgramInstructionActor> getProgramInstructionActor() {
        return this.programInstructionActor;
    }
}
