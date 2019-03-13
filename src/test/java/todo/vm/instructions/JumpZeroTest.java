package todo.vm.instructions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Test;

import todo.vm.Register;
import todo.vm.Value;
import todo.vm.exceptions.EmptyHandException;
import todo.vm.exceptions.VmRuntimeException;

public class JumpZeroTest extends BaseInstructionTest {
    @Test
    public void testEquals() {
        assertEquals(new Jump(), new Jump());
        assertNotEquals(new Jump().getId(), new Jump().getId());
    }

    @Test
    public void testJumpWithNonZeroHand() {
        this.state.setRegister(Register.MAIN_HAND, Value.number(42));
        jump();
        // No jump happened so the program counter is still 0
        assertEquals(Value.number(0), this.state.getRegister(Register.PROGRAM_COUNTER));
    }

    @Test
    public void testJumpWithZeroHand() {
        this.state.setRegister(Register.MAIN_HAND, Value.number(0));
        jump();
        // A jump happened so the program counter is no longer 0
        assertNotEquals(Value.number(0), this.state.getRegister(Register.PROGRAM_COUNTER));
    }

    @Test(expected = EmptyHandException.class)
    public void testJumpWithEmptyHand() throws VmRuntimeException {
        this.state.setRegister(Register.MAIN_HAND, Value.empty());
        this.state.setRegister(Register.PROGRAM_COUNTER, Value.number(0));
        final JumpZero jump = new JumpZero();
        fallibleExecute(jump, jump.getTarget());
    }

    private void jump() {
        this.state.setRegister(Register.PROGRAM_COUNTER, Value.number(0));
        final JumpZero jump = new JumpZero();
        execute(jump, jump.getTarget());
    }
}
