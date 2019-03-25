package todo.controller.program;

import java.util.Objects;

import todo.vm.instructions.Instruction;

class AddCommand extends AbstractCommand {
    private final Instruction toAdd;
    private final int index;

    public AddCommand(final Program program, final int index, final Instruction toAdd) {
        super(program);
        this.toAdd = Objects.requireNonNull(toAdd);
        this.index = index;
    }

    @Override
    protected void onExecute() {
        this.receiver.add(this.index, this.toAdd);
    }

    @Override
    protected void onUnexecute() {
        this.receiver.remove(this.index);
    }
}
