package todo.vm.instructions;

import todo.vm.MicrocodeBuilder;

/**
 * The input instruction takes a value from the input queue, and if that's empty
 * it ends the program. When there is a value in the main hand the existing
 * value will be discarded.
 */
public class Input implements Instruction {
    @Override
    public void buildMicrocode(final MicrocodeBuilder builder) {
        builder.add(new MicroDropMainHand());
        builder.add(new MicroInput());
    }
}
