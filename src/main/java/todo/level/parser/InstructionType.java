package todo.level.parser;

import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.Output;

/**
 * This enumeration contains all of the possible types of {@link Instruction}
 * with a reference to an instance of each instruction. It is used by the parser
 * to slim the search for the matching {@link Instruction} while parsing.
 */
public enum InstructionType {

    INPUT(new Input()),
    OUTPUT(new Output()),
    JUMP(new Jump()),
    TARGET(new DummyTarget());

    private final Instruction instruction;

    private InstructionType(final Instruction instruction) {
        this.instruction = instruction;
    }

    public Instruction getInstruction() {
        return this.instruction;
    }
}
