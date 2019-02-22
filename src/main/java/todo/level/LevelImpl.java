package todo.level;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.IntStream;

import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelImpl implements Level {

    private final String title;
    private final int number;
    private final int memoryAddresses;
    private final Set<Instruction> allowedIntructions;
    private final List<Instruction> solution;
    private final List<Value> addressValue;

    /**
     * Private constructor allowing Builder Pattern to work. Builder allows for
     * better creation of levels.
     */
    private LevelImpl(final String title, final int number, final int registers, final Set<Instruction> allowed,
            final List<Instruction> solution, final List<Optional<Value>> values) {
        this.title = title;
        this.number = number;
        this.memoryAddresses = registers;
        this.allowedIntructions = allowed;
        this.solution = solution;
        this.addressValue = new ArrayList<>();
        values.forEach(opt -> this.addressValue.add(opt.orElseGet(Value::empty)));
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public int getNumber() {
        return this.number;
    }

    @Override
    public int getMemoryAddressCount() {
        return this.memoryAddresses;
    }

    @Override
    public Set<Instruction> getAllowedInstructions() {
        return Collections.unmodifiableSet(this.allowedIntructions);
    }

    @Override
    public List<Instruction> getSolution() {
        return Collections.unmodifiableList(this.solution);
    }

    @Override
    public Value getMemoryAddressValue(final int index) {
        return this.addressValue.get(index);
    }

    @Override
    public boolean equals(final Object other) {
        if (other instanceof Level) {
            final Level obj = (Level) other;
            if (obj.getTitle() == this.title && obj.getNumber() == getNumber()
                    && obj.getMemoryAddressCount() == getMemoryAddressCount()
                    && obj.getAllowedInstructions().equals(getAllowedInstructions())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Level " + getNumber() + ": " + this.title;
    }

    public static class LevelBuilder {

        private final String title;
        private final int number;
        private final int registers;
        private final Set<Instruction> allowedInstructions;
        private final List<Instruction> solution;
        private final List<Optional<Value>> addressValue;

        public LevelBuilder(final String title, final int number, final int registers) {
            if (registers < 0 || number < 0) {
                throw new IllegalArgumentException();
            }
            this.title = Objects.requireNonNull(title);
            this.number = number;
            this.registers = registers;
            this.allowedInstructions = new HashSet<>();
            this.solution = new ArrayList<>();
            this.addressValue = new ArrayList<>();
            IntStream.range(0, registers).forEach(i -> this.addressValue.add(Optional.empty()));
        }

        public LevelBuilder addAllowedInstruction(final Instruction instruction) {
            this.allowedInstructions.add(Objects.requireNonNull(instruction));
            return this;
        }

        public LevelBuilder addToSolution(final Instruction solution) {
            this.solution.add(Objects.requireNonNull(solution));
            return this;
        }

        public LevelBuilder addValueToAddress(final Value value, final int index) {
            this.addressValue.set(index, Optional.of(value));
            return this;
        }

        public Level build() {
            checkArgument(this.allowedInstructions.isEmpty());
            checkArgument(this.solution.isEmpty());
            this.solution.forEach(instr -> {
                checkArgument(!this.allowedInstructions.contains(instr));
            });
            return new LevelImpl(this.title, this.number, this.registers, this.allowedInstructions, this.solution,
                    this.addressValue);
        }

        private void checkArgument(final boolean condition) {
            if (condition) {
                throw new IllegalArgumentException();
            }
        }
    }

}
