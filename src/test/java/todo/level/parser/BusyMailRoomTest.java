package todo.level.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.Before;
import org.junit.Test;

import todo.level.LevelImpl;
import todo.level.inputs.RandomIntegersGenerator;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Jump;
import todo.vm.instructions.JumpInstruction;
import todo.vm.instructions.Output;

public class BusyMailRoomTest extends BaseParserTest {
    private static final String FILE_PATH = "assets/levels/BusyMailRoom.xml";
    private JumpInstruction mainLoop;

    @Before
    public void init() {
        this.mainLoop = new Jump();
        final RandomIntegersGenerator generator = new RandomIntegersGenerator();
        generator.setInitialValues(Stream.generate(Value::empty).limit(12).collect(Collectors.toList()));
        generator.setMax(10).setMin(1);
        super.builtLevel = new LevelImpl.LevelBuilder().setTitle("Busy Mail Room")
                                                       .setDescription(
                                                               "Grab each thing from the INPUT and drop each one into the OUTPUT. You have a new instruction!")
                                                       .setInputGenerator(generator)
                                                       .setMemoryRows(0)
                                                       .setMemoryColumns(0)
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
