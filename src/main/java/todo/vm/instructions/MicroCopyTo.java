package todo.vm.instructions;

import todo.vm.Action;
import todo.vm.Register;
import todo.vm.Value;
import todo.vm.VmCode;
import todo.vm.VmState;
import todo.vm.exceptions.EmptyHandException;
import todo.vm.exceptions.VmRuntimeException;

class MicroCopyTo implements MicroInstruction {
    private final int memoryAddress;

    public MicroCopyTo(final int memoryAddress) {
        this.memoryAddress = memoryAddress;
    }

    @Override
    public Action execute(final VmState state, final VmCode code) throws VmRuntimeException {
        final Value hand = state.getRegister(Register.MAIN_HAND);
        if (!hand.isPresent()) {
            throw new EmptyHandException();
        }
        state.setMemoryAddress(this.memoryAddress, hand);
        return Action.copyTo(this.memoryAddress);
    }
}
