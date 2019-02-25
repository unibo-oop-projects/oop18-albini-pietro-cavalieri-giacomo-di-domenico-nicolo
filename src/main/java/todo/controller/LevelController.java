package todo.controller;

import java.util.List;
import java.util.Set;

import com.badlogic.gdx.Screen;

import todo.controller.program.ProgramManager;
import todo.vm.Action;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

/**
 * A LevelController is used to wrap a Level and access its data or modify the
 * current program being written by the user through a {@link ProgramManager}
 */
public interface LevelController {
    /**
     * @return the level's title
     */
    String getLevelTitle();

    /**
     * @return the level's starting memory addresses
     */
    List<Value> getLevelMemoryAddresses();

    /**
     * @return the level's allowed instructions
     */
    Set<Class<? extends Instruction>> getLevelAllowedInstructions();

    /**
     * Performs a step executing the next instruction in the level's current program
     *
     * @return the {@link Action} performed
     */
    Action step();

    /**
     * Resets the current level
     */
    void stop();

    /**
     * @return the {@link ProgramManager} of the program of the current level
     */
    ProgramManager getProgramManager();

    /**
     * @return the {@link Screen} corresponding to the current {@link Level}
     */
    Screen getLevelScreen();
}
