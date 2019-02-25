package todo.vm.instructions;

import todo.vm.MicrocodeBuilder;

/**
 * The output instruction puts the value held in the hand in the output queue,
 * and clears the hand. When the hand is empty an exception will be raised.
 */
public class Output extends BaseInstruction implements Instruction {
    @Override
    public void buildMicrocode(final MicrocodeBuilder builder) {
        builder.add(new MicroOutput());
    }

    @Override
    public boolean equals(final Object other) {
        return other instanceof Output;
    }
}
