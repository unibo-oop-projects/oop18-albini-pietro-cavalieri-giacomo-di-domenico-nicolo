package todo.controller.program;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import todo.vm.instructions.Instruction;

/**
 * This class represents the program being built by the user, that is a sequence
 * of {@link Instruction} that can be modified by adding, moving or removing
 * one.
 */
class Program {
    private final List<Instruction> instructions;

    public Program() {
        this.instructions = new ArrayList<>();
    }

    List<Instruction> getInstructions() {
        return Collections.unmodifiableList(this.instructions);
    }

    void move(final int from, final int to) {
        if (from != to) {
            this.instructions.add(to, this.instructions.remove(from));
        }
    }

    void add(final int to, final Instruction instruction) {
        if (to >= this.instructions.size()) {
            this.instructions.add(Objects.requireNonNull(instruction));
        } else {
            this.instructions.add(to, Objects.requireNonNull(instruction));
        }
    }

    void remove(final int from) {
        this.instructions.remove(from);
    }

    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Program && this.instructions.equals(((Program) obj).getInstructions());
    }
}
