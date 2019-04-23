package todo.model.level.inputs;

import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.Before;
import org.junit.Test;

import todo.vm.Value;

public class ModifierTest {
    private List<Value> initialValues;

    @Before
    public void init() {
        this.initialValues = Stream.generate(Value::empty).limit(10).collect(Collectors.toList());
    }

    @Test
    public void testEnsureZero() {
        new EnsureZeros(2).setInitialValues(this.initialValues).update();
        assertTrue(
                this.initialValues.stream().filter(Value::isPresent).filter(val -> val.asNumber() == 0).count() == 2);
    }

    @Test
    public void testEnsureNegative() {
        new EnsureNegatives(2).setInitialValues(this.initialValues).update();
        assertTrue(this.initialValues.stream().filter(Value::isPresent).filter(val -> val.asNumber() < 0).count() == 2);
    }

    @Test
    public void testEnsurePositive() {
        new EnsurePositives(2).setInitialValues(this.initialValues).update();
        assertTrue(this.initialValues.stream().filter(Value::isPresent).filter(val -> val.asNumber() > 0).count() == 2);
    }

    @Test
    public void testEnsureChars() {
        new EnsureChars(2).setInitialValues(this.initialValues).update();
        assertTrue(this.initialValues.stream().filter(Value::isASCII).count() == 2);
    }

    @Test
    public void testEnsureLastZero() {
        new EnsureLastZero().setInitialValues(this.initialValues).update();
        assertTrue(this.initialValues.get(this.initialValues.size() - 1).equals(Value.number(0)));
    }
}
