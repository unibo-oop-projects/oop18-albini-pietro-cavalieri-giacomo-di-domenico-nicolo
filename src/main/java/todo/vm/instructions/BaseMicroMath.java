package todo.vm.instructions;

import todo.vm.Action;
import todo.vm.Register;
import todo.vm.Value;
import todo.vm.VmCode;
import todo.vm.VmState;
import todo.vm.exceptions.EmptyHandException;
import todo.vm.exceptions.EmptyMemoryAddressException;
import todo.vm.exceptions.VmRuntimeException;

abstract class BaseMicroMath implements MicroInstruction {
    private final int memoryAddress;

    protected BaseMicroMath(final int memoryAddress) {
        this.memoryAddress = memoryAddress;
    }

    @Override
    public Action execute(final VmState state, final VmCode code) throws VmRuntimeException {
        final Value hand = state.getRegister(Register.MAIN_HAND);
        if (!hand.isPresent()) {
            throw new EmptyHandException();
        }
        final Value memory = state.getMemoryAddress(this.memoryAddress);
        if (!memory.isPresent()) {
            throw new EmptyMemoryAddressException();
        }
        state.setRegister(Register.MAIN_HAND, Value.number(calc(hand.asNumber(), memory.asNumber())));
        return getAction(this.memoryAddress);
    }

    protected abstract int calc(int number1, int number2);

    protected abstract Action getAction(int memoryAddress);
}
