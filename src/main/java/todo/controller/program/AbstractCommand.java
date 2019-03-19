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
    final public void execute() {
        Checks.require(!this.executed, new IllegalStateException("Can not execute the same Command twice"));
        this.executed = true;
        onExecute();
    }

    abstract protected void onExecute();

    @Override
    final public void unexecute() {
        Checks.require(this.executed, new IllegalStateException("Can not unexecute a Command that wasn't executed"));
        this.executed = false;
        onUnexecute();
    }

    abstract protected void onUnexecute();
}
