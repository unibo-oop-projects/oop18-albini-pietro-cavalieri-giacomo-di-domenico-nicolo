package todo.level;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.IntStream;

import todo.level.inputs.InputGenerator;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelBuilderImpl implements LevelBuilder {
    private String title;
    private final Set<Class<? extends Instruction>> allowedInstructions;
    private final List<Instruction> solution;
    private final List<Optional<Value>> addressesValues;
    private InputGenerator inputGenerator;
    private boolean alreadyBuilt = false;

    public LevelBuilderImpl() {
        this.allowedInstructions = new HashSet<>();
        this.solution = new ArrayList<>();
        this.addressesValues = new ArrayList<>();
    }

    @Override
    public LevelBuilder addAllowedInstruction(final Class<? extends Instruction> instruction) {
        this.allowedInstructions.add(Objects.requireNonNull(instruction));
        return this;
    }

    @Override
    public LevelBuilder addToSolution(final Instruction solution) {
        this.solution.add(Objects.requireNonNull(solution));
        return this;
    }

    @Override
    public LevelBuilder addValueToAddress(final Value value, final int index) {
        this.addressesValues.set(index, Optional.of(value));
        return this;
    }

    @Override
    public LevelBuilder setTitle(final String title) {
        this.title = Objects.requireNonNull(title);
        return this;
    }

    @Override
    public LevelBuilder setInputGenerator(final InputGenerator generator) {
        this.inputGenerator = Objects.requireNonNull(generator);
        return this;
    }

    @Override
    public LevelBuilder setMemoryAddressesCount(final int memoryAddresses) {
        if (Objects.requireNonNull(memoryAddresses) < 0) {
            throw new IllegalArgumentException();
        }
        IntStream.range(0, memoryAddresses).forEach(i -> this.addressesValues.add(Optional.empty()));
        return this;
    }

    @Override
    public Level build() {
        Objects.requireNonNull(this.title);
        Objects.requireNonNull(this.inputGenerator);
        if (this.alreadyBuilt) {
            throw new UnsupportedOperationException("Can't build twice with the same Builder");
        }
        this.alreadyBuilt = true;
        return new LevelImpl(this.title, this.allowedInstructions, this.solution, this.addressesValues,
                this.inputGenerator);
    }
}