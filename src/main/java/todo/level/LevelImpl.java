package todo.level;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelImpl implements Level {

    private final String title;
    private final int number;
    private final int memoryAddresses;
    private final List<Instruction> allowedIntructions;
    private final List<Instruction> solution;
    private final List<Value> addressValue;

    /**
     * Private constructor allowing Builder Pattern to work. Builder allows for
     * better creation of levels.
     */
    private LevelImpl(final String title, final int number, final int registers, final List<Instruction> allowed,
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
    public List<Instruction> getAllowedInstructions() {
        return Collections.unmodifiableList(this.allowedIntructions);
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
        private final List<Instruction> allowedInstructions = new ArrayList<>();
        private final List<Instruction> solution = new ArrayList<>();
        private final List<Optional<Value>> addressValue = new ArrayList<>();

        public LevelBuilder(final String title, final int number, final int registers) {
            if (registers <= 0 || number < 0) {
                throw new IllegalArgumentException();
            }
            this.title = title;
            this.number = number;
            this.registers = registers;
            for (int i = 0; i < registers; i++) {
                this.addressValue.add(Optional.empty());
            }
        }

        public LevelBuilder addAllowedInstruction(final Instruction instruction) {
            this.allowedInstructions.add(instruction);
            return this;
        }

        public LevelBuilder addToSolution(final Instruction solution) {
            this.solution.add(solution);
            return this;
        }

        public LevelBuilder addValueToAddress(final Value value, final int index) {
            this.addressValue.set(index, Optional.of(value));
            return this;
        }

        public Level build() {
            if (this.allowedInstructions.equals(Collections.emptyList())
                    || this.allowedInstructions.stream().distinct().count() > this.allowedInstructions.size()) {
                throw new IllegalArgumentException();
            }
            if (this.solution.equals(Collections.emptyList())) {
                throw new IllegalArgumentException();
            }
            this.solution.forEach(instr -> {
                if (!this.allowedInstructions.contains(instr)) {
                    throw new IllegalArgumentException();
                }
            });
            return new LevelImpl(this.title, this.number, this.registers, this.allowedInstructions, this.solution,
                    this.addressValue);
        }
    }

}
