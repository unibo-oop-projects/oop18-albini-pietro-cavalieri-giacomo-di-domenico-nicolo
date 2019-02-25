package todo.vm.instructions;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import todo.vm.Register;
import todo.vm.Value;

public class MicroJumpConditionTrueTest extends BaseMicroInstructionTest {
    @Test
    public void test() {
        assertEquals(Value.empty(), this.state.getRegister(Register.JUMP_CONDITION));
        execute(new MicroJumpConditionTrue());
        assertEquals(Value.number(1), this.state.getRegister(Register.JUMP_CONDITION));
    }
}
