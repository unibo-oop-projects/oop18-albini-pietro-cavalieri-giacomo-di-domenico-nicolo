package todo.controller.program;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import todo.vm.instructions.Instruction;

class ClearCommand extends AbstractCommand {
    private final List<Instruction> removedInstructions;

    public ClearCommand(final Program program) {
        super(program);
        this.removedInstructions = new ArrayList<>();
    }

    @Override
    protected void onExecute() {
        this.removedInstructions.addAll(this.receiver.getInstructions());
        IntStream.range(0, this.receiver.getInstructions().size()).forEach(i -> this.receiver.remove(0));
    }

    @Override
    protected void onUnexecute() {
        IntStream.range(0, this.removedInstructions.size())
                 .forEach(i -> this.receiver.add(i, this.removedInstructions.get(i)));
    }

}
