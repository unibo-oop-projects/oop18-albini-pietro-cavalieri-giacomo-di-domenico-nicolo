package todo.level;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import todo.level.inputs.InputGenerator;
import todo.utils.UniqueId;
import todo.utils.UniqueIdGenerator;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelImpl implements Level {
    private final String title;
    private final UniqueId id;
    // reflection used because allowed instructions can't be instances, it would
    // cause problems for instructions with variables
    private final Set<Class<? extends Instruction>> allowedInstructions;
    private final List<Instruction> solution;
    private final List<Value> memoryAddresses;
    private final InputGenerator inputGenerator;

    /**
     * Protected constructor because only {@link LevelBuilderImpl} can create new
     * instances of Level
     */
    protected LevelImpl(final String title, final Set<Class<? extends Instruction>> allowed,
            final List<Instruction> solution, final List<Optional<Value>> values, final InputGenerator inputGenerator) {
        // this checks are here since the constructor is protected
        checkArgument(allowed.isEmpty());
        checkArgument(solution.isEmpty());
        solution.forEach(instr -> {
            checkArgument(!allowed.contains(instr.getClass()));
        });
        this.title = title;
        this.allowedInstructions = allowed;
        this.solution = solution;
        this.id = UniqueIdGenerator.getInstance().next();
        this.memoryAddresses = new ArrayList<>();
        this.inputGenerator = Objects.requireNonNull(inputGenerator);
        values.forEach(opt -> this.memoryAddresses.add(opt.orElseGet(Value::empty)));
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public Set<Class<? extends Instruction>> getAllowedInstructions() {
        return Collections.unmodifiableSet(this.allowedInstructions);
    }

    @Override
    public List<Instruction> getSolution() {
        return Collections.unmodifiableList(this.solution);
    }

    @Override
    public List<Value> getMemoryAddresses() {
        return this.memoryAddresses;
    }

    @Override
    public boolean equals(final Object other) {
        return (other instanceof Level) && ((Level) other).getTitle().equals(this.title)
                && ((Level) other).getMemoryAddresses().equals(this.memoryAddresses);
    }

    @Override
    public String toString() {
        return "Level: " + this.title;
    }

    @Override
    public List<Value> getInput(final int limit) {
        return this.inputGenerator.getNewInput(limit);
    }

    private void checkArgument(final boolean condition) {
        if (condition) {
            throw new IllegalStateException();
        }
    }

    @Override
    public UniqueId getId() {
        return this.id;
    }

}
