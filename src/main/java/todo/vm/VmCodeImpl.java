package todo.vm;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import todo.utils.UniqueId;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.MicroInstruction;

/**
 * This class represents the code executed by the VM.
 */
public class VmCodeImpl implements VmCode {
    private final List<MicroInstruction> microcode;
    private final Map<UniqueId, Integer> instrToIdx;

    public VmCodeImpl() {
        this.microcode = new ArrayList<>();
        this.instrToIdx = new HashMap<>();
    }

    /**
     * Add an instruction to the code. This converts the instruction into microcode
     * and stores it.
     *
     * @param instr the instruction to add
     * @throws IllegalArgumentException if the instruction was added previously
     */
    public void addInstruction(final Instruction instr) {
        Objects.requireNonNull(instr);
        if (this.instrToIdx.containsKey(instr.getId())) {
            throw new IllegalArgumentException("duplicate instruction: " + instr.getId());
        }
        this.instrToIdx.put(instr.getId(), size());
        instr.buildMicrocode(this.microcode::add);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int size() {
        return this.microcode.size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public MicroInstruction get(final int idx) {
        if (idx >= 0 && idx < this.microcode.size()) {
            return this.microcode.get(idx);
        } else {
            throw new IllegalArgumentException("invalid instruction index: " + idx);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getInstructionIndex(final Instruction instr) {
        final UniqueId id = Objects.requireNonNull(instr).getId();
        if (this.instrToIdx.containsKey(id)) {
            return this.instrToIdx.get(id);
        } else {
            throw new IllegalArgumentException("instruction not part of the code: " + id);
        }
    }
}
