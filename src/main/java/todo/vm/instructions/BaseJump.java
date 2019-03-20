package todo.vm.instructions;

import todo.vm.MicrocodeBuilder;

public abstract class BaseJump extends BaseInstruction implements JumpInstruction {
    private final Instruction target;

    public BaseJump() {
        this.target = new JumpTarget();
    }

    @Override
    public Instruction getTarget() {
        return this.target;
    }

    private static class JumpTarget extends BaseInstruction implements Instruction {
        @Override
        public void buildMicrocode(final MicrocodeBuilder builder) {
            // No microcode is generated for a jump target.
        }

        @Override
        public boolean isDummy() {
            return true;
        }

        @Override
        public boolean equals(final Object other) {
            return other instanceof JumpTarget;
        }
    }
}
