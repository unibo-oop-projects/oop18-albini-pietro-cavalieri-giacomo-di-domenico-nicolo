package todo.controller.program;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import todo.vm.instructions.Instruction;

public class ProgramManagerImpl implements ProgramManager {
    private final Program program;
    private final List<ProgramCommand> commands;
    private int historyPosition;

    public ProgramManagerImpl() {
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
        addNewCommand(new AddCommand(this.program, to, Objects.requireNonNull(instruction)));
    }

    @Override
    public void remove(final int from) {
        addNewCommand(new RemoveCommand(this.program, from));
    }

    @Override
    public void undo() {
        require(this.historyPosition > 0, new IllegalStateException());
        this.historyPosition--;
        this.commands.get(this.historyPosition).unexecute();
    }

    @Override
    public void redo() {
        require(this.historyPosition < this.commands.size(), new IllegalStateException());
        this.commands.get(this.historyPosition).execute();
        this.historyPosition++;
    }

    private void require(final boolean condition, final RuntimeException exception) {
        if (!condition) {
            throw exception;
        }
    }
}
