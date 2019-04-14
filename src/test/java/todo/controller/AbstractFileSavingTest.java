package todo.controller;

import java.io.File;
import java.io.IOException;

import org.junit.After;
import org.junit.Before;

import todo.controller.program.DummyClipboard;
import todo.controller.program.Program;
import todo.level.Level;
import todo.level.LevelsStorageImpl;

/**
 * Abstract class extended by any test that involves any action that would save
 * a Program.
 */
public abstract class AbstractFileSavingTest {
    protected final static String SAVE_DIRECTORY = System.getProperty("user.home")
            + System.getProperty("file.separator") + ".todo";
    protected final String savingFile;
    protected final Level level;
    private Program backupProgram;

    public AbstractFileSavingTest(final String levelTitle) throws IOException {
        this.level = new LevelsStorageImpl().getLevel(levelTitle);
        this.savingFile = SAVE_DIRECTORY + System.getProperty("file.separator") + levelTitle;
    }

    @Before
    public final void prepareTest() {
        this.backupProgram = SaveManager.loadProgram(this.level, new DummyClipboard());
        new File(this.savingFile).delete();
        onBefore();
    }

    protected void onBefore() {

    }

    @After
    public final void restoreProgram() {
        SaveManager.saveProgram(this.backupProgram, this.level);
        onAfter();
    }

    protected void onAfter() {

    }
}
