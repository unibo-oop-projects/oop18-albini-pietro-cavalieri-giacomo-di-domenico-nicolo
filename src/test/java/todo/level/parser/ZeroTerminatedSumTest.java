package todo.level.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.Before;
import org.junit.Test;

import todo.level.LevelImpl;
import todo.level.inputs.EnsureLastZero;
import todo.level.inputs.EnsureNegative;
import todo.level.inputs.EnsureZero;
import todo.level.inputs.RandomIntegersGenerator;
import todo.vm.Value;
import todo.vm.instructions.Add;
import todo.vm.instructions.CopyFrom;
import todo.vm.instructions.CopyTo;
import todo.vm.instructions.Decr;
import todo.vm.instructions.Incr;
import todo.vm.instructions.Input;
import todo.vm.instructions.Jump;
import todo.vm.instructions.JumpInstruction;
import todo.vm.instructions.JumpNegative;
import todo.vm.instructions.JumpZero;
import todo.vm.instructions.Output;
import todo.vm.instructions.Sub;

public class ZeroTerminatedSumTest extends BaseParserTest {
    private static final String FILE_PATH = "assets/levels/ZeroTerminatedSum.xml";

    private JumpInstruction goToInput;
    private JumpInstruction inputZero;
    private JumpInstruction terminateSum;
    private JumpInstruction iterateSum;

    @Before
    public void init() {
        this.goToInput = new Jump();
        this.inputZero = new JumpZero();
        this.terminateSum = new JumpZero();
        this.iterateSum = new Jump();
        final RandomIntegersGenerator generator = new RandomIntegersGenerator();
        final List<Value> initialValues = Stream.generate(Value::empty).limit(20).collect(Collectors.toList());
        generator.setInitialValues(initialValues);
        generator.setMax(10).setMin(-10);
        new EnsureZero(5).setInitialValues(initialValues).update();
        new EnsureNegative(2).setInitialValues(initialValues).update();
        new EnsureLastZero(1).setInitialValues(initialValues).update();
        super.builtLevel = new LevelImpl.LevelBuilder().setTitle("Zero Terminated Sum")
                                                       .setDescription(
                                                               "The INPUT is filled with zero terminated strings!\nAdd together all the numbers in each string. When you reach the end of a string (marked by a ZERO), put your sum in the OUTPUT.\nReset and repeat for each string.")
                                                       .setInputGenerator(generator)
                                                       .setMemoryRows(2)
                                                       .setMemoryColumns(3)
                                                       .addAllowedInstruction(Input.class)
                                                       .addAllowedInstruction(Output.class)
                                                       .addAllowedInstruction(CopyFrom.class)
                                                       .addAllowedInstruction(CopyTo.class)
                                                       .addAllowedInstruction(Add.class)
                                                       .addAllowedInstruction(Sub.class)
                                                       .addAllowedInstruction(Incr.class)
                                                       .addAllowedInstruction(Decr.class)
                                                       .addAllowedInstruction(Jump.class)
                                                       .addAllowedInstruction(JumpZero.class)
                                                       .addAllowedInstruction(JumpNegative.class)
                                                       .addAllowedInstruction(new Jump().getTarget().getClass())
                                                       .addToSolution(this.goToInput)
                                                       .addToSolution(this.terminateSum.getTarget())
                                                       .addToSolution(new CopyFrom(0))
                                                       .addToSolution(this.inputZero.getTarget())
                                                       .addToSolution(new Output())
                                                       .addToSolution(this.goToInput.getTarget())
                                                       .addToSolution(new Input())
                                                       .addToSolution(this.inputZero)
                                                       .addToSolution(this.iterateSum.getTarget())
                                                       .addToSolution(new CopyTo(0))
                                                       .addToSolution(new Input())
                                                       .addToSolution(this.terminateSum)
                                                       .addToSolution(new Add(0))
                                                       .addToSolution(this.iterateSum)
                                                       .addValueToAddress(Value.number(0), 5)
                                                       .build();
    }

    @Override
    protected String getFilePath() {
        return FILE_PATH;
    }

    @Override
    @Test
    public void testInput() {
        final List<Value> values = super.parsedLevel.getInput();
        values.stream().map(Value::asNumber).forEach(val -> {
            assertTrue(val <= 10 && val >= -10);
        });
        assertEquals(Value.number(0), values.get(values.size() - 1));
    }
}
