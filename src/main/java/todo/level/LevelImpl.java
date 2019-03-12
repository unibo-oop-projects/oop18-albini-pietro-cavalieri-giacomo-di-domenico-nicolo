package todo.level;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.IntStream;

import todo.level.inputs.InputGenerator;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelImpl implements Level {
    private final String title;
    // reflection used because allowed instructions can't be instances, it would
    // cause problems for instructions with variables
    private final String description;
    private final Set<Class<? extends Instruction>> allowedInstructions;
    private final List<Instruction> solution;
    private final List<Value> memoryAddresses;
    private final InputGenerator inputGenerator;

    /**
     * Private constructor because only {@link LevelBuilder} can create new
     * instances of Level
     */
    private LevelImpl(final String title, final Set<Class<? extends Instruction>> allowed, final String description,
            final List<Instruction> solution, final List<Optional<Value>> values, final InputGenerator inputGenerator) {
        // this checks are here since the constructor is protected
        require(!allowed.isEmpty(), new IllegalStateException());
        require(!solution.isEmpty(), new IllegalStateException());
        solution.forEach(instr -> {
            require(allowed.contains(instr.getClass()), new IllegalStateException());
        });
        // requireNonNull is not needed because it was already done in
        this.title = title;
        this.description = description;
        this.allowedInstructions = allowed;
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
    public String getDescription() {
        return this.description;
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
    public List<Value> getInput() {
        return this.inputGenerator.getNewInput();
    }

    @Override
    public boolean equals(final Object other) {
        return (other instanceof Level) && ((Level) other).getTitle().equals(this.title);
    }

    @Override
    public String toString() {
        return "Level: " + this.title;
    }

    private void require(final boolean condition, final RuntimeException exception) {
        if (!condition) {
            throw exception;
        }
    }

    /**
     * Inner static class to generate new instances of {@link Level}
     */
    public static class LevelBuilder {
        private String title;
        private final Set<Class<? extends Instruction>> allowedInstructions;
        private final List<Instruction> solution;
        private final List<Optional<Value>> addressesValues;
        private InputGenerator inputGenerator;
        private String description;
        private boolean alreadyBuilt = false;

        public LevelBuilder() {
            this.allowedInstructions = new HashSet<>();
            this.solution = new ArrayList<>();
            this.addressesValues = new ArrayList<>();
        }

        public LevelBuilder addAllowedInstruction(final Class<? extends Instruction> instruction) {
            this.allowedInstructions.add(Objects.requireNonNull(instruction));
            return this;
        }

        public LevelBuilder addToSolution(final Instruction solution) {
            this.solution.add(Objects.requireNonNull(solution));
            return this;
        }

        public LevelBuilder addValueToAddress(final Value value, final int index) {
            this.addressesValues.set(index, Optional.of(value));
            return this;
        }

        public LevelBuilder setTitle(final String title) {
            this.title = Objects.requireNonNull(title);
            return this;
        }

        public LevelBuilder setDescription(final String description) {
            this.description = Objects.requireNonNull(description);
            return this;
        }

        public LevelBuilder setInputGenerator(final InputGenerator generator) {
            this.inputGenerator = Objects.requireNonNull(generator);
            return this;
        }

        public LevelBuilder setMemoryAddressesCount(final int memoryAddresses) {
            if (Objects.requireNonNull(memoryAddresses) < 0) {
                throw new IllegalArgumentException();
            }
            IntStream.range(0, memoryAddresses).forEach(i -> this.addressesValues.add(Optional.empty()));
            return this;
        }

        public Level build() {
            if (this.alreadyBuilt) {
                throw new UnsupportedOperationException("Can't build twice with the same Builder");
            }
            this.alreadyBuilt = true;
            return new LevelImpl(this.title, this.allowedInstructions, this.description, this.solution,
                    this.addressesValues, this.inputGenerator);
        }
    }

}
