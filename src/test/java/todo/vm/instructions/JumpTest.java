package todo.vm.instructions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Test;

import todo.vm.Register;
import todo.vm.Value;

public class JumpTest extends BaseInstructionTest {
    @Test
    public void testEquals() {
        assertEquals(new Jump(), new Jump());
        assertNotEquals(new Jump().getId(), new Jump().getId());
    }

    @Test
    public void testJump() {
        this.state.setRegister(Register.PROGRAM_COUNTER, Value.number(0));
        final Jump jump = new Jump();
        execute(jump, jump.getTarget());
        assertNotEquals(Value.number(0), this.state.getRegister(Register.PROGRAM_COUNTER));
    }
}
