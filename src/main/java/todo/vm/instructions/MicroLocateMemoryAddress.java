package todo.vm.instructions;

import todo.vm.Action;
import todo.vm.VmCode;
import todo.vm.VmState;
import todo.vm.exceptions.VmRuntimeException;

class MicroLocateMemoryAddress implements MicroInstruction {
    private final int memoryAddress;

    public MicroLocateMemoryAddress(final int memoryAddress) {
        this.memoryAddress = memoryAddress;
    }

    @Override
    public Action execute(final VmState state, final VmCode code) throws VmRuntimeException {
        return Action.locateMemoryAddress(this.memoryAddress);
    }
}
