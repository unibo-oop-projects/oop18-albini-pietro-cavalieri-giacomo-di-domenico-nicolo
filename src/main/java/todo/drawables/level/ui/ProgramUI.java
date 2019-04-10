package todo.drawables.level.ui;

import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop;

import todo.utils.Disposable;
import todo.vm.instructions.Instruction;

/**
 * This interface represents the program UI.
 */
public interface ProgramUI extends Disposable {
    /**
     * @return the drag and drop utility for handling the draggable actors
     */
    DragAndDrop getDragAndDrop();

    /**
     * Refresh the program UI and sync it with the loaded program.
     */
    void refresh();

    /**
     * Add an instruction to the program and refresh the UI.
     *
     * @param instruction is the instruction to be added
     * @param to is the position of the instruction
     */
    void add(Instruction instruction, int to);

    /**
     * Move an instruction in the program and refresh the UI.
     *
     * @param instruction is the instruction to be moved
     * @param to is the new position of the instruction
     */
    void move(Instruction instruction, int to);

    /**
     * Remove an instruction from the program and refresh the UI.
     *
     * @param instruction is the instruction to be removed
     */
    void remove(Instruction instruction);

    /**
     * Replace an instruction with another one and refresh the UI.
     *
     * @param oldInstruction is the old instruction
     * @param newInstruction is the new instruction
     */
    void replace(Instruction oldInstruction, Instruction newInstruction);

    /**
     * Get the position of an instruction.
     *
     * @param instruction is the instruction to check
     * @return the position of the specified instruction
     */
    int getPosition(Instruction instruction);

    /**
     * @return the number of instructions in the program
     */
    int getInstructionsCount();
}
