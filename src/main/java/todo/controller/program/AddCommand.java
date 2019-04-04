package todo.controller.program;

import java.util.List;
import java.util.Objects;

import todo.vm.instructions.Instruction;

class AddCommand extends AbstractCommand {
    private final Instruction toAdd;
    private final int index;

    public AddCommand(final List<Instruction> instructions, final int index, final Instruction toAdd) {
        super(instructions);
        this.toAdd = Objects.requireNonNull(toAdd);
        this.index = index;
    }

    @Override
    protected void onExecute() {
        if (this.index >= this.instructions.size()) {
            this.instructions.add(this.toAdd);
        } else {
            this.instructions.add(this.index, this.toAdd);
        }
    }

    @Override
    protected void onUnexecute() {
        this.instructions.remove(this.index);
    }
}
