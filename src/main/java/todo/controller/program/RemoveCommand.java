package todo.controller.program;

import java.util.List;

import todo.vm.instructions.Instruction;

class RemoveCommand extends AddCommand {
    public RemoveCommand(final List<Instruction> instructions, final int index) {
        super(instructions, index, instructions.get(index));
    }

    @Override
    protected void onExecute() {
        super.onUnexecute();
    }

    @Override
    protected void onUnexecute() {
        super.onExecute();
    }
}
