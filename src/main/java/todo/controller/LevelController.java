package todo.controller;

import com.badlogic.gdx.Screen;

import todo.controller.program.ProgramManager;
import todo.vm.Action;

/**
 * A LevelController is used to wrap a Level and access its data or modify the
 * current program being written by the user through a {@link ProgramManager}
 */
public interface LevelController {
    // TODO: wrapper methods to obtain the level's data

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
