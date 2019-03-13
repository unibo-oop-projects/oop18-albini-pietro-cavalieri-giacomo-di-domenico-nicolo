package todo.vm.instructions;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import todo.vm.Action;
import todo.vm.Register;
import todo.vm.Value;
import todo.vm.exceptions.EmptyHandException;
import todo.vm.exceptions.VmRuntimeException;

public class MicroJumpConditionZeroTest extends BaseMicroInstructionTest {
    @Test
    public void testWithNonZeroHand() {
        this.state.setRegister(Register.MAIN_HAND, Value.number(42));
        assertEquals(Action.none(), execute(new MicroJumpConditionZero()));
        assertEquals(Value.number(0), this.state.getRegister(Register.JUMP_CONDITION));
    }

    @Test
    public void testWithZeroHand() {
        this.state.setRegister(Register.MAIN_HAND, Value.number(0));
        assertEquals(Action.none(), execute(new MicroJumpConditionZero()));
        assertEquals(Value.number(1), this.state.getRegister(Register.JUMP_CONDITION));
    }

    @Test(expected = EmptyHandException.class)
    public void testWithEmptyHand() throws VmRuntimeException {
        this.state.setRegister(Register.MAIN_HAND, Value.empty());
        fallibleExecute(new MicroJumpConditionZero());
    }
}
