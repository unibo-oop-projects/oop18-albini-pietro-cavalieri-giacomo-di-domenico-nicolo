package todo.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.After;
import org.junit.Test;

import todo.controller.program.Program;
import todo.controller.program.ProgramImpl;
import todo.level.Level;
import todo.level.LevelsStorageImpl;
import todo.vm.instructions.Decr;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Output;

public class SavingManagerTest {
    private final static String SAVE_DIRECTORY = System.getProperty("user.home") + System.getProperty("file.separator")
            + ".todo";
    private final static List<Instruction> BASE_INSTRUCTIONS = Arrays.asList(new Input(), new Output());

    private final String savingFile;
    private final Level level;
    private final Program program;

    public SavingManagerTest() throws IOException {
        this.program = new ProgramImpl(
                BASE_INSTRUCTIONS.stream().map(Instruction::getClass).collect(Collectors.toSet()));
        this.level = new LevelsStorageImpl().getLevel("Mail Room");
        this.savingFile = SAVE_DIRECTORY + System.getProperty("file.separator") + this.level.getTitle();
    }

    @After
    public void removeSavings() {
        new File(this.savingFile).delete();
    }

    @Test
    public void testSave() {
        SavingManager.saveProgram(this.program, this.level);
        assertTrue(new File(this.savingFile).exists());
    }

    @Test
    public void testLoad() {
        SavingManager.saveProgram(this.program, this.level);
        final Program loadedProgram = SavingManager.loadProgram(this.level).get();
        assertEquals(this.program, loadedProgram);
    }

    @Test
    public void testWrongSave() {
        final Program wrongProgram = new ProgramImpl(Arrays.asList(new Decr(0)),
                new LinkedHashSet<>(Arrays.asList(Decr.class)));
        SavingManager.saveProgram(wrongProgram, this.level);
        assertFalse(new File(this.savingFile).exists());
    }

    @Test
    public void testWrongLoad() {
        final Level testLevel = new ;
    }

}
