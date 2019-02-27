package todo.controller.program;

import todo.vm.instructions.Instruction;

class AddCommand extends AbstractCommand {
    private final Instruction toAdd;
    private final int index;

    public AddCommand(final Program program, final int index, final Instruction toAdd) {
        super(program);
        this.toAdd = toAdd;
        this.index = index;
    }

    @Override
    public void execute() {
        super.execute();
        this.receiver.add(this.index, this.toAdd);
    }

    @Override
    public void unexecute() {
        super.unexecute();
        this.receiver.remove(this.index);
    }
}
