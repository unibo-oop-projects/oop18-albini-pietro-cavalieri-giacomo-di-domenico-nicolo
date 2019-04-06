package todo.controller.saving;

import java.util.Optional;

import todo.controller.program.Program;
import todo.level.Level;

public interface SavingManager {
    /**
     * This method allows the controller to save a {@link Program} associated with a
     * level so that it can be restored when the user starts the level in a
     * different game session.
     *
     * @param programToSave the {@link Program} to be saved
     * @param levelName the {@link Level}'s name associated with the program
     */
    void saveProgram(Program programToSave, String levelName);

    /**
     * With this method a {@link Level}'s {@link Program} (if any) can be restored
     * from a file.
     *
     * @param level the {@link Level} whose {@link Program} has to be restored
     * @return a {@link Program} associated with the level if there's one stored
     */
    Optional<Program> loadProgram(Level level);
}
