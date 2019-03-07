package todo.controller.program;

import java.util.List;

import todo.vm.instructions.Instruction;

/**
 * This interface represents a manager that allows to modify a Program without
 * directly interacting with it; in addition, it provides the user the
 * possibility to undo/redo the changes applied to the program.
 */
public interface ProgramManager {
    /**
     * @return the list of instructions currently stored by the program
     */
    List<Instruction> getInstructions();

    /**
     * @param from the index of the instruction to be moved
     * @param to   the index where the instruction will be placed. Shifts the
     *             element currently at that position (if any) and any subsequent
     *             elements to the right
     */
    void move(int from, int to);

    /**
     * @param to          the index where the instruction will be placed causing a
     *                    shift of the element currently at that position (if any)
     *                    and any subsequent elements to the right
     * @param instruction the instruction to be added
     */
    void add(int to, Instruction instruction);

    /**
     * @param from the index of the instruction to be removed
     */
    void remove(int from);

    /**
     * Undo the last performed action on the program of the level
     */
    void undo();

    /**
     * Redo the last undone action
     */
    void redo();
}
