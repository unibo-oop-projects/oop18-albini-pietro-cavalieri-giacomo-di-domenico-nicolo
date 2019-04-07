package todo.drawables.level.ui;

/**
 * This interface represents a {@link ProgramInstructionActor} with an
 * associated target.
 */
public interface JumpProgramInstructionActor extends ProgramInstructionActor {
    /**
     * @return the target button of the jump
     */
    ProgramInstructionActor getTarget();

    /**
     * @return the label of the jump
     */
    int getLabel();
}
