package todo.vm.instructions;

import todo.vm.MicrocodeBuilder;
import todo.vm.printer.PrintableInstruction;
import todo.vm.printer.PrinterState;

public abstract class BaseJump extends BaseInstruction implements JumpInstruction {
    private final PrintableInstruction target;

    public BaseJump() {
        this.target = new JumpTarget();
    }

    @Override
    public PrintableInstruction getTarget() {
        return this.target;
    }

    private static class JumpTarget extends BaseInstruction {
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

        @Override
        public String generatePrintableString(final PrinterState state) {
            return state.getJumpLabel(getId()) + ":";
        }
    }
}
