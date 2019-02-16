package todo.vm.instructions;

import todo.vm.DummyVmState;

abstract class BaseMicroInstructionTest {
    protected DummyVmState state;

    public BaseMicroInstructionTest() {
        this.state = new DummyVmState();
    }
}
