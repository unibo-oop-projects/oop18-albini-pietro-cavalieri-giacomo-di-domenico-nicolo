package todo.controller.program;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import todo.utils.Checks;
import todo.vm.instructions.Instruction;

/**
 * This class represents the program being built by the user, that is a sequence
 * of {@link Instruction}s that can be modified by adding, moving, replacing or
 * removing one.
 */
public class ProgramImpl implements Program {
    private final static int MAX_HISTORY_LAYERS = 20;

    private final Set<Class<? extends Instruction>> allowedInstructions;
    private final List<ProgramCommand> commandsHistory;
    private final List<Instruction> instructions;
    private int historyPosition;

    public ProgramImpl(final Set<Class<? extends Instruction>> allowedInstructions) {
        this.allowedInstructions = new LinkedHashSet<>(Objects.requireNonNull(allowedInstructions));
        this.commandsHistory = new ArrayList<>();
        this.instructions = new ArrayList<>();
        this.historyPosition = 0;
    }

    public ProgramImpl(final List<Instruction> instructions,
            final Set<Class<? extends Instruction>> allowedInstructions) {
        this(allowedInstructions);
        if (instructions.stream().allMatch(instr -> this.allowedInstructions.contains(instr.getClass()))) {
            this.instructions.addAll(instructions);
        }
    }

    @Override
    public List<Instruction> getInstructions() {
        return Collections.unmodifiableList(this.instructions);
    }

    @Override
    public int getInstructionIndex(final Instruction instruction) {
        final int index = this.instructions.stream()
                                           .map(Instruction::getId)
                                           .collect(Collectors.toList())
                                           .indexOf(instruction.getId());
        Checks.require(index != -1, NoSuchElementException.class);
        return index;
    }

    @Override
    public void move(final int from, final int to) {
        // A useless action will not be recorded in the history of the program
        if (from != to) {
            addNewCommand(new MoveCommand(this.instructions, from, to));
        }
    }

    @Override
    public void replace(final int index, final Instruction instruction) {
        if (this.allowedInstructions.contains(Objects.requireNonNull(instruction).getClass())) {
            addNewCommand(new ReplaceCommand(this.instructions, index, instruction));
        }
    }

    @Override
    public void add(final int to, final Instruction instruction) {
        if (this.allowedInstructions.contains(Objects.requireNonNull(instruction).getClass())) {
            addNewCommand(new AddCommand(this.instructions, to, instruction));
        }
    }

    @Override
    public void remove(final int from) {
        addNewCommand(new RemoveCommand(this.instructions, from));
    }

    @Override
    public void clear() {
        if (!this.instructions.isEmpty()) {
            addNewCommand(new ClearCommand(this.instructions));
        }
    }

    @Override
    public boolean canUndo() {
        return this.historyPosition > 0;
    }

    @Override
    public void undo() {
        Checks.require(canUndo(), IllegalStateException.class);
        this.historyPosition--;
        this.commandsHistory.get(this.historyPosition).unexecute();
    }

    @Override
    public boolean canRedo() {
        return this.historyPosition < this.commandsHistory.size();
    }

    @Override
    public void redo() {
        Checks.require(canRedo(), IllegalStateException.class);
        this.commandsHistory.get(this.historyPosition).execute();
        this.historyPosition++;
    }

    private void addNewCommand(final ProgramCommand command) {
        if (canRedo()) {
            this.commandsHistory.subList(this.historyPosition, this.commandsHistory.size()).clear();
        }
        if (this.commandsHistory.size() == MAX_HISTORY_LAYERS) {
            this.commandsHistory.remove(0);
            this.historyPosition--;
        }
        command.execute();
        this.commandsHistory.add(command);
        this.historyPosition++;
    }

    @Override
    public boolean equals(final Object obj) {
        return obj instanceof ProgramImpl && this.instructions.equals(((ProgramImpl) obj).getInstructions());
    }
}
