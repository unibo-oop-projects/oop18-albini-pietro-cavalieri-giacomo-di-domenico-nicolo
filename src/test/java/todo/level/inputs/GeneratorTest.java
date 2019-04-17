package todo.level.inputs;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import todo.vm.Value;

public class GeneratorTest {

    @Test
    public void testIntegersGenerator() {
        final RandomIntegersGenerator generator = new RandomIntegersGenerator();
        generator.setMin(1);
        generator.setMax(20);
        generator.setSize(12);
        generator.getNewInput().stream().map(Value::asNumber).forEach(nat -> {
            assertTrue(nat >= 1 && nat <= 20);
        });
        assertEquals(12, generator.getNewInput().size());
    }

    @Test
    public void testZeroTerminatedNumbers() {
        final ZeroTerminatedNumbersGenerator generator = new ZeroTerminatedNumbersGenerator();
        generator.setMin(1);
        generator.setMax(20);
        generator.setSize(1000);
        final List<Value> values = generator.getNewInput();
        assertEquals(1000, values.size());
        assertEquals(300, values.stream().filter(val -> val.equals(Value.number(0))).count(), 50);
        assertTrue(values.get(values.size() - 1).equals(Value.number(0)));
    }

    @Test
    public void testZeroTerminatedStrings() {
        final ZeroTerminatedStringsGenerator generator = new ZeroTerminatedStringsGenerator();
        // Continues...
        assertThat(generator.getNewInput(), hasItems(Value.ascii((char) 72), Value.ascii((char) 73), Value.number(0),
                Value.ascii((char) 72), Value.ascii((char) 79), Value.ascii((char) 87)));
    }

}
