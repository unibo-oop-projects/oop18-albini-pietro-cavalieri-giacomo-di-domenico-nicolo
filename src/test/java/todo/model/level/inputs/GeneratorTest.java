package todo.model.level.inputs;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.Test;

import todo.model.level.inputs.RandomIntegersGenerator;
import todo.vm.Value;

public class GeneratorTest {

    @Test
    public void testIntegersGenerator() {
        final List<Value> initialValues = Stream.generate(Value::empty).limit(12).collect(Collectors.toList());
        final RandomIntegersGenerator generator = new RandomIntegersGenerator(initialValues);
        generator.setMin(1).setMax(20);
        generator.getNewInput().stream().map(Value::asNumber).forEach(nat -> {
            assertTrue(nat >= 1 && nat <= 20);
        });
        assertEquals(12, generator.getNewInput().size());
    }

}
