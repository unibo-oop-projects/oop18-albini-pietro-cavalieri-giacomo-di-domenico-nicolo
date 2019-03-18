package todo.level.inputs;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import todo.vm.Value;

public class GeneratorTest {

    @Test
    public void testNaturalGenerator() {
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
        assertEquals(1000, generator.getNewInput().size());
        assertEquals(300, generator.getNewInput().stream().filter(val -> val.equals(Value.number(0))).count(), 50);
    }

    @Test
    public void testZeroTerminatedStrings() {
        final ZeroTerminatedStringsGenerator generator = new ZeroTerminatedStringsGenerator();
        generator.setSize(2);
        assertThat(generator.getNewInput(), hasItems(Value.ascii((char) 72), Value.ascii((char) 73), Value.number(0),
                Value.ascii((char) 72), Value.ascii((char) 79), Value.ascii((char) 87)));
    }

}
