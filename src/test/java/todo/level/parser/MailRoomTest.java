package todo.level.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import todo.level.LevelImpl;
import todo.level.inputs.RandomIntegersGenerator;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Jump;
import todo.vm.instructions.JumpInstruction;
import todo.vm.instructions.Output;

public class MailRoomTest extends BaseParserTest {
    private static final String FILE_PATH = "assets/levels/MailRoom.xml";
    private JumpInstruction mainLoop;

    @Before
    public void init() {
        this.mainLoop = new Jump();
        super.builtLevel = new LevelImpl.LevelBuilder().setTitle("Mail Room")
                                                       .setDescription(
                                                               "Grab each thing from the INPUT and drop each one into the OUTPUT.")
                                                       .setInputGenerator(new RandomIntegersGenerator().setSize(12)
                                                                                                       .setMax(10)
                                                                                                       .setMin(1))
                                                       .setMemoryRows(0)
                                                       .setMemoryColumns(0)
                                                       .setMemoryAddressesCount()
                                                       .addAllowedInstruction(Input.class)
                                                       .addAllowedInstruction(Output.class)
                                                       .addAllowedInstruction(Jump.class)
                                                       .addAllowedInstruction(new Jump().getTarget().getClass())
                                                       .addToSolution(this.mainLoop.getTarget())
                                                       .addToSolution(new Input())
                                                       .addToSolution(new Output())
                                                       .addToSolution(this.mainLoop)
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
            assertTrue(nat >= 1 && nat <= 20);
        });
        assertEquals(12, super.parsedLevel.getInput().size());
    }
}
