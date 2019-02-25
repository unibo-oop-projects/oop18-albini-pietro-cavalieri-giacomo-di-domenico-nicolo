package todo.vm;

import java.util.ArrayList;
import java.util.List;

import todo.vm.instructions.Instruction;
import todo.vm.instructions.MicroInstruction;

/**
 * This class represents the code executed by the VM.
 */
class Code {
    private final List<MicroInstruction> microcode;

    public Code() {
        this.microcode = new ArrayList<>();
    }

    /**
     * Add an instruction to the code. This converts the instruction into microcode
     * and stores it.
     *
     * @param instr the instruction to add
     */
    public void addInstruction(final Instruction instr) {
        instr.buildMicrocode(this.microcode::add);
    }

    /**
     * @return the size of the code
     */
    public int size() {
        return this.microcode.size();
    }

    /**
     * @param idx the index you want to fetch
     * @throws IllegalArgumentException if idx is greater than the program length
     * @return the microinstruction at the provided index
     */
    public MicroInstruction get(final int idx) {
        if (idx >= 0 && idx < this.microcode.size()) {
            return this.microcode.get(idx);
        } else {
            throw new IllegalArgumentException("invalid instruction index: " + idx);
        }
    }
}
