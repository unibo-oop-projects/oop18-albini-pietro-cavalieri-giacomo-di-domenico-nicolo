package todo.vm;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Test;

public class ActionTest {
    @Test
    public void testToString() {
        assertEquals("NONE", Action.none().toString());
        assertEquals("PICK_INPUT", Action.pickInput().toString());
    }

    @Test
    public void testEquals() {
        assertEquals(Action.none(), Action.none());
        assertNotEquals(Action.none(), Action.pickInput());
    }

    @Test
    public void testGetKind() {
        assertEquals(Action.none().getKind(), ActionKind.NONE);
        assertEquals(Action.pickInput().getKind(), ActionKind.PICK_INPUT);
        assertEquals(Action.dropOutput().getKind(), ActionKind.DROP_OUTPUT);
    }
}
