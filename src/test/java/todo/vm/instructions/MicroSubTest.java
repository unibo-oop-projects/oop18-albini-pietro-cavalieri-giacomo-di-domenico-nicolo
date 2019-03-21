package todo.vm.instructions;

import org.junit.Test;

import todo.vm.Action;
import todo.vm.Value;
import todo.vm.exceptions.EmptyHandException;
import todo.vm.exceptions.EmptyMemoryAddressException;
import todo.vm.exceptions.VmRuntimeException;

public class MicroSubTest extends BaseMicroMathTest {
    @Test
    public void testValid() {
        calc(42, 10, 32, Action::sub);
    }

    @Test(expected = EmptyHandException.class)
    public void testEmptyHand() throws VmRuntimeException {
        fallibleCalc(Value.empty(), Value.number(0), 0, Action::sub);
    }

    @Test(expected = EmptyMemoryAddressException.class)
    public void testEmptyMemoryAddress() throws VmRuntimeException {
        fallibleCalc(Value.number(0), Value.empty(), 0, Action::sub);
    }

    @Override
    protected MicroInstruction getInstance(final int memoryAddress) {
        return new MicroSub(memoryAddress);
    }
}
