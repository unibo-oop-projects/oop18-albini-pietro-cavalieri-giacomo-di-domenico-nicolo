package todo.controller.program;

import java.util.Objects;

import todo.utils.Checks;

abstract class AbstractCommand implements ProgramCommand {
    protected final Program receiver;
    private boolean executed;

    public AbstractCommand(final Program program) {
        this.receiver = Objects.requireNonNull(program);
        this.executed = false;
    }

    @Override
    public final void execute() {
        Checks.require(!this.executed, IllegalStateException.class, "Can not execute the same Command twice");
        this.executed = true;
        onExecute();
    }

    abstract protected void onExecute();

    @Override
    public final void unexecute() {
        Checks.require(this.executed, IllegalStateException.class, "Can not unexecute a Command that wasn't executed");
        this.executed = false;
        onUnexecute();
    }

    abstract protected void onUnexecute();
}
