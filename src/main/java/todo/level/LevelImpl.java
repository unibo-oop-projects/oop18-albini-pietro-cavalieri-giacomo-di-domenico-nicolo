package todo.level;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import todo.level.inputs.InputGenerator;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelImpl implements Level {

    private final String title;
    // reflection used because allowed instructions can't be instances, it would
    // cause problems for instructions with variables
    private final Set<Class<? extends Instruction>> allowedIntructions;
    private final List<Instruction> solution;
    private final List<Value> memoryAddresses;
    private final InputGenerator inputGenerator;

    /**
     * Protected constructor because only {@link LevelFactoryImpl} can create new
     * instances of Level
     */
    protected LevelImpl(final String title, final Set<Class<? extends Instruction>> allowed,
            final List<Instruction> solution, final List<Optional<Value>> values, final InputGenerator inputGenerator) {
        this.title = title;
        this.allowedIntructions = allowed;
        this.solution = solution;
        this.memoryAddresses = new ArrayList<>();
        this.inputGenerator = inputGenerator;
        values.forEach(opt -> this.memoryAddresses.add(opt.orElseGet(Value::empty)));
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public Set<Class<? extends Instruction>> getAllowedInstructions() {
        return Collections.unmodifiableSet(this.allowedIntructions);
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
    public List<Value> getInput() {
        return this.inputGenerator.getNewInput();
    }

}
