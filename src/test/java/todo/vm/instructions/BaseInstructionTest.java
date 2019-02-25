package todo.vm.instructions;

import static org.junit.Assert.fail;

import java.util.ArrayList;
import java.util.List;

import todo.vm.Action;
import todo.vm.DummyVmState;
import todo.vm.VmCodeImpl;
import todo.vm.exceptions.VmRuntimeException;

abstract class BaseInstructionTest {
    protected final List<Action> executedActions;
    protected DummyVmState state;

    protected BaseInstructionTest() {
        this.executedActions = new ArrayList<>();
        this.state = new DummyVmState();
    }

    protected void fallibleExecute(final Instruction instr) throws VmRuntimeException {
        final List<MicroInstruction> microcode = new ArrayList<>();
        instr.buildMicrocode(microcode::add);
        final VmCodeImpl code = new VmCodeImpl();
        code.addInstruction(instr);
        for (final MicroInstruction micro : microcode) {
            final Action result = micro.execute(this.state, code);
            if (!result.equals(Action.none())) {
                this.executedActions.add(result);
            }
        }
    }

    protected void execute(final Instruction instr) {
        try {
            fallibleExecute(instr);
        } catch (final VmRuntimeException e) {
            fail(e.toString());
        }
    }
}
