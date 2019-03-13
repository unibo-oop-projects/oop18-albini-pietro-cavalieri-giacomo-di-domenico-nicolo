package todo.level.parser;

import java.util.Objects;

import todo.vm.MicrocodeBuilder;
import todo.vm.instructions.BaseInstruction;
import todo.vm.instructions.Jump;

/**
 * This class is exclusively used by the parser to manage the {@link Jump}
 * labels.
 */
public class DummyTarget extends BaseInstruction {

    private String label;

    public void setLabel(final String label) {
        this.label = Objects.requireNonNull(label);
    }

    public String getLabel() {
        return this.label;
    }

    @Override
    public void buildMicrocode(final MicrocodeBuilder builder) {
        // No microcode generated for DummyTarget
    }

}
