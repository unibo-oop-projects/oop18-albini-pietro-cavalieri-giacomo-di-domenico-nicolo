package todo.controller.program;

import todo.vm.instructions.Instruction;

class RemoveCommand extends AbstractCommand {
    private final Instruction removed;
    private final int index;

    public RemoveCommand(final Program program, final int index) {
        super(program);
        this.removed = program.getInstructions().get(index);
        this.index = index;
    }

    @Override
    protected void onExecute() {
        this.receiver.remove(this.index);
    }

    @Override
    protected void onUnexecute() {
        this.receiver.add(this.index, this.removed);
    }
}
