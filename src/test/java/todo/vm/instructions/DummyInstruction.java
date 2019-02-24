package todo.vm.instructions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import todo.vm.MicrocodeBuilder;

public class DummyInstruction implements Instruction {
    private final List<MicroInstruction> microcode;

    public DummyInstruction(final MicroInstruction... microcode) {
        this.microcode = new ArrayList<>(Arrays.asList(microcode));
    }

    @Override
    public void buildMicrocode(final MicrocodeBuilder builder) {
        for (final MicroInstruction micro : this.microcode) {
            builder.add(micro);
        }
    }
}
