package todo.vm.instructions;

import todo.vm.Action;
import todo.vm.Register;
import todo.vm.Value;
import todo.vm.VmCode;
import todo.vm.VmState;
import todo.vm.exceptions.EmptyHandException;
import todo.vm.exceptions.VmRuntimeException;

class MicroJumpConditionZero implements MicroInstruction {
    @Override
    public Action execute(final VmState state, final VmCode code) throws VmRuntimeException {
        final Value hand = state.getRegister(Register.MAIN_HAND);
        if (!hand.isPresent()) {
            throw new EmptyHandException();
        }
        state.setRegister(Register.JUMP_CONDITION, Value.number(hand.asNumber() == 0 ? 1 : 0));
        return Action.none();
    }
}
