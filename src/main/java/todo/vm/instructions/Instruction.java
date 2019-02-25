package todo.vm.instructions;

import todo.utils.Identifiable;
import todo.vm.MicrocodeBuilder;

/**
 * This interface represents an instruction, which is part of the program
 * submitted by the VM consumer to the VM itself.
 */
public interface Instruction extends Identifiable {
    /**
     * Add the microinstructions needed to execute this instruction to the provided
     * builder. This method is supposed to be called only by the VM.
     *
     * @param builder
     */
    public void buildMicrocode(MicrocodeBuilder builder);
}
