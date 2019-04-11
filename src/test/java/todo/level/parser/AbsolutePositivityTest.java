package todo.level.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import todo.level.LevelImpl;
import todo.level.inputs.RandomIntegersGenerator;
import todo.vm.Value;
import todo.vm.instructions.Add;
import todo.vm.instructions.CopyFrom;
import todo.vm.instructions.CopyTo;
import todo.vm.instructions.Input;
import todo.vm.instructions.Jump;
import todo.vm.instructions.JumpInstruction;
import todo.vm.instructions.JumpNegative;
import todo.vm.instructions.JumpZero;
import todo.vm.instructions.Output;
import todo.vm.instructions.Sub;

public class AbsolutePositivityTest extends BaseParserTest {
    private static final String FILE_PATH = "assets/levels/AbsolutePositivity.xml";

    private JumpInstruction goToInput;
    private JumpInstruction ifPositive;
    private JumpInstruction ifNegative;

    @Before
    public void init() {
        this.goToInput = new Jump();
        this.ifPositive = new Jump();
        this.ifNegative = new JumpNegative();
        super.builtLevel = new LevelImpl.LevelBuilder().setTitle("Absolute Positivity")
                                                       .setDescription(
                                                               "Send each thing from INPUT to OUTPUT. BUT, if a number is negative, first remove its negative sign.")
                                                       .setMemoryRows(3)
                                                       .setMemoryColumns(1)
                                                       .setMemoryAddressesCount()
                                                       .setInputGenerator(new RandomIntegersGenerator().setSize(10)
                                                                                                       .setMax(10)
                                                                                                       .setMin(-10))
                                                       .addAllowedInstruction(Input.class)
                                                       .addAllowedInstruction(Output.class)
                                                       .addAllowedInstruction(CopyFrom.class)
                                                       .addAllowedInstruction(CopyTo.class)
                                                       .addAllowedInstruction(Add.class)
                                                       .addAllowedInstruction(Sub.class)
                                                       .addAllowedInstruction(Jump.class)
                                                       .addAllowedInstruction(JumpZero.class)
                                                       .addAllowedInstruction(JumpNegative.class)
                                                       .addAllowedInstruction(new Jump().getTarget().getClass())
                                                       .addToSolution(this.goToInput)
                                                       .addToSolution(this.ifNegative.getTarget())
                                                       .addToSolution(new CopyTo(0))
                                                       .addToSolution(new Sub(0))
                                                       .addToSolution(new Sub(0))
                                                       .addToSolution(this.ifPositive.getTarget())
                                                       .addToSolution(new Output())
                                                       .addToSolution(this.goToInput.getTarget())
                                                       .addToSolution(new Input())
                                                       .addToSolution(this.ifNegative)
                                                       .addToSolution(this.ifPositive)
                                                       .build();
    }

    @Override
    protected String getFilePath() {
        return FILE_PATH;
    }

    @Override
    @Test
    public void testInput() {
        super.parsedLevel.getInput().stream().map(Value::asNumber).forEach(nat -> {
            assertTrue(nat >= -10 && nat <= 10);
        });
        assertEquals(10, super.parsedLevel.getInput().size());
    }

}
