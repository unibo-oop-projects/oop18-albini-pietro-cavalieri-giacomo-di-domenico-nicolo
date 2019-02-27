package todo.controller.program;

/**
 * A ProgramCommand is an entity used by the {@link ProgramManager} to execute
 * its different methods upon a Program and have the possibility to undo/redo
 * any changes.
 */
interface ProgramCommand {
    /**
     * The Command perfomes its operation on the receiving Program
     */
    void execute();

    /**
     * The Command unexecutes its operation on the receiving Program
     */
    void unexecute();
}
