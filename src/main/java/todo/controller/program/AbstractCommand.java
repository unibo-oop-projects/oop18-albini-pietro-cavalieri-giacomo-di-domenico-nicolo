package todo.controller.program;

import java.util.Objects;

abstract class AbstractCommand implements ProgramCommand {
    protected final Program receiver;
    private boolean executed;

    public AbstractCommand(final Program program) {
        this.receiver = Objects.requireNonNull(program);
        this.executed = false;
    }

    @Override
    public void execute() {
        if (this.executed) {
            throw new IllegalStateException("Can not execute the same Command twice");
        }
        this.executed = true;
    }

    @Override
    public void unexecute() {
        if (!this.executed) {
            throw new IllegalStateException("Can not unexecute a Command that wasn't executed");
        }
        this.executed = false;
    }
}
