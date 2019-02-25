package todo.vm.instructions;

import todo.vm.MicrocodeBuilder;

/**
 * The jump instruction always jumps to the target.
 */
public class Jump extends BaseJump implements Instruction {
    @Override
    public void buildMicrocode(final MicrocodeBuilder builder) {
        builder.add(new MicroJumpConditionTrue());
        builder.add(new MicroJump(getTarget()));
    }

    @Override
    public boolean equals(final Object other) {
        return other instanceof Jump;
    }
}
