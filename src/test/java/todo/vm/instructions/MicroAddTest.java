package todo.vm.instructions;

import org.junit.Test;

import todo.vm.Action;
import todo.vm.Value;
import todo.vm.exceptions.EmptyHandException;
import todo.vm.exceptions.EmptyMemoryAddressException;
import todo.vm.exceptions.VmRuntimeException;

public class MicroAddTest extends BaseMicroMathTest {
    @Test
    public void testValid() {
        calc(42, 10, 52, Action::add);
    }

    @Test(expected = EmptyHandException.class)
    public void testEmptyHand() throws VmRuntimeException {
        fallibleCalc(Value.empty(), Value.number(0), 0, Action::add);
    }

    @Test(expected = EmptyMemoryAddressException.class)
    public void testEmptyMemoryAddress() throws VmRuntimeException {
        fallibleCalc(Value.number(0), Value.empty(), 0, Action::add);
    }

    @Override
    protected MicroInstruction getInstance(final int memoryAddress) {
        return new MicroAdd(memoryAddress);
    }
}
