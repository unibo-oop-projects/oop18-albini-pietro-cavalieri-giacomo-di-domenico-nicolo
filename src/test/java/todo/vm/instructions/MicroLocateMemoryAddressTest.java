package todo.vm.instructions;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import todo.vm.Action;

public class MicroLocateMemoryAddressTest extends BaseMicroInstructionTest {
    @Test
    public void testMicroInstruction() {
        assertEquals(Action.locateMemoryAddress(1), execute(new MicroLocateMemoryAddress(1)));
    }
}
