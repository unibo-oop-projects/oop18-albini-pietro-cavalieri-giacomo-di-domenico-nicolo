package todo.rooms;

import todo.controller.LevelController;
import todo.screens.RoomScreen;
import todo.vm.instructions.Instruction;

public interface RoomController {
    Room getRoom();

    LevelController getLevelController();

    RoomScreen getRoomScreen();

    void onPlay();

    void onStop();

    void onStep();

    void onUndo();

    void onRedo();

    void onCopy();

    void onPaste();

    boolean canUndo();

    boolean canRedo();

    boolean isPlaying();

    boolean canStep();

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
