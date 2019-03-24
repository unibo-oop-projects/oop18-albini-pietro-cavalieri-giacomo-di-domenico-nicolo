package todo.controller.program;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import todo.utils.Checks;
import todo.vm.instructions.Instruction;

public class ProgramManagerImpl implements ProgramManager {
    private final Set<Class<? extends Instruction>> allowedInstructions;
    private final Program program;
    private final List<ProgramCommand> commands;
    private int historyPosition;

    public ProgramManagerImpl(final Set<Class<? extends Instruction>> allowedInstructions) {
        this.allowedInstructions = new LinkedHashSet<>(Objects.requireNonNull(allowedInstructions));
        this.program = new Program();
        this.commands = new ArrayList<>();
        this.historyPosition = 0;
    }

    @Override
    public List<Instruction> getInstructions() {
        return Collections.unmodifiableList(this.program.getInstructions());
    }

    private void addNewCommand(final ProgramCommand command) {
        Objects.requireNonNull(command);
        if (this.historyPosition < this.commands.size()) {
            this.commands.subList(this.historyPosition, this.commands.size()).clear();
        }
        command.execute();
        this.commands.add(command);
        this.historyPosition++;
    }

    @Override
    public void move(final int from, final int to) {
        addNewCommand(new MoveCommand(this.program, from, to));
    }

    @Override
    public void add(final int to, final Instruction instruction) {
        if (this.allowedInstructions.contains(Objects.requireNonNull(instruction).getClass())) {
            addNewCommand(new AddCommand(this.program, to, Objects.requireNonNull(instruction)));
        }
    }

    @Override
    public void remove(final int from) {
        addNewCommand(new RemoveCommand(this.program, from));
    }

    @Override
    public void undo() {
        Checks.require(this.historyPosition > 0, IllegalStateException.class);
        this.historyPosition--;
        this.commands.get(this.historyPosition).unexecute();
    }

    @Override
    public void redo() {
        Checks.require(this.historyPosition < this.commands.size(), IllegalStateException.class);
        this.commands.get(this.historyPosition).execute();
        this.historyPosition++;
    }
}
