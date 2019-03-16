package todo.vm.instructions;

import todo.vm.Action;
import todo.vm.Register;
import todo.vm.Value;
import todo.vm.VmCode;
import todo.vm.VmState;
import todo.vm.exceptions.EmptyMemoryAddressException;
import todo.vm.exceptions.VmRuntimeException;

class MicroCopyFrom implements MicroInstruction {
    private final int memoryAddress;

    public MicroCopyFrom(final int memoryAddress) {
        this.memoryAddress = memoryAddress;
    }

    @Override
    public Action execute(final VmState state, final VmCode code) throws VmRuntimeException {
        final Value content = state.getMemoryAddress(this.memoryAddress);
        if (!content.isPresent()) {
            throw new EmptyMemoryAddressException();
        }
        state.setRegister(Register.MAIN_HAND, content);
        return Action.copyFrom(this.memoryAddress);
    }
}
