package todo.vm.instructions;

import java.util.ArrayList;
import java.util.List;

import todo.vm.Action;
import todo.vm.DummyVmState;

abstract class BaseInstructionTest {
    protected final List<Action> executedActions;
    protected DummyVmState state;

    protected BaseInstructionTest() {
        this.executedActions = new ArrayList<>();
        this.state = new DummyVmState();
    }

    protected void execute(final Instruction instr) {
        final List<MicroInstruction> microcode = new ArrayList<>();
        instr.buildMicrocode(micro -> microcode.add(micro));
        for (final MicroInstruction micro : microcode) {
            final Action result = micro.execute(this.state);
            if (!result.equals(Action.none())) {
                this.executedActions.add(result);
            }
        }
    }
}
