package todo.level;

import java.util.Collections;
import java.util.List;

import todo.vm.instructions.Instruction;

public class LevelImpl implements Level {

    private final String title;
    private final int number;
    private final int registers;
    private final List<Instruction> allowedIntructions;
    private final List<Instruction> solution;

//    private final String toString = "Level " + this.number + ": " + this.title;
    /**
     * Private constructor allowing Builder Pattern to work. Builder allows for
     * better creation of levels.
     */
    private LevelImpl(final String title, final int number, final int registers, final List<Instruction> allowed,
            final List<Instruction> solution) {
        this.title = title;
        this.number = number;
        this.registers = registers;
        this.allowedIntructions = allowed;
        this.solution = solution;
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
        return this.registers;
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
        private List<Instruction> allowedInstructions;
        private List<Instruction> solution;

        public LevelBuilder(final String title, final int number, final int registers) {
            if (registers <= 0 || number < 0) {
                throw new IllegalArgumentException();
            }
            this.title = title;
            this.number = number;
            this.registers = registers;
        }

        public LevelBuilder setAllowedInstructions(final List<Instruction> instructions) {
            this.allowedInstructions = instructions;
            return this;
        }

        public LevelBuilder setSolution(final List<Instruction> solution) {
            this.solution = solution;
            return this;
        }

        public Level build() {
            if (this.allowedInstructions == null
                    || this.allowedInstructions.stream().distinct().count() > this.allowedInstructions.size()) {
                throw new IllegalArgumentException();
            }
            if (this.solution == null) {
                throw new IllegalArgumentException();
            }
            return new LevelImpl(this.title, this.number, this.registers, this.allowedInstructions, this.solution);
        }
    }
}
