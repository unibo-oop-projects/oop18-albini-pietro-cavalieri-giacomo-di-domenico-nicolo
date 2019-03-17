package todo.vm.instructions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.function.Function;

import todo.vm.Action;
import todo.vm.Register;
import todo.vm.Value;
import todo.vm.exceptions.VmRuntimeException;

abstract class BaseMicroMathTest extends BaseMicroInstructionTest {
    protected void calc(final int number1, final int number2, final int expected,
            final Function<Integer, Action> actionBuilder) {
        try {
            fallibleCalc(Value.number(number1), Value.number(number2), expected, actionBuilder);
        } catch (final VmRuntimeException e) {
            fail("calc failed: " + e.toString());
        }
    }

    protected void fallibleCalc(final Value number1, final Value number2, final int expected,
            final Function<Integer, Action> actionBuilder) throws VmRuntimeException {
        this.state.setMemoryAddresses(Arrays.asList(number2));
        this.state.setRegister(Register.MAIN_HAND, number1);
        assertEquals(actionBuilder.apply(0), fallibleExecute(getInstance(0)));
        assertEquals(Value.number(expected), this.state.getRegister(Register.MAIN_HAND));
        assertEquals(number2, this.state.getMemoryAddress(0));
    }

    protected abstract MicroInstruction getInstance(int memoryAddress);
}
