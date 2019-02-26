package todo.level;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.IntStream;

import todo.level.inputs.InputGenerator;
import todo.level.inputs.InputType;
import todo.level.inputs.RandomNaturalsGenerator;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelBuilderImpl implements LevelBuilder {

    private final String title;
    private final Set<Class<? extends Instruction>> allowedInstructions;
    private final List<Instruction> solution;
    private final List<Optional<Value>> addressesValues;
    private final InputGenerator inputGenerator;
    private boolean alreadyBuilt = false;

    public LevelBuilderImpl(final String title, final int registers, final InputType inputType) {
        if (registers < 0) {
            throw new IllegalArgumentException();
        }
        this.title = Objects.requireNonNull(title);
        this.allowedInstructions = new HashSet<>();
        this.solution = new ArrayList<>();
        this.addressesValues = new ArrayList<>();
        this.inputGenerator = initializeInputGenerator(Objects.requireNonNull(inputType));
        IntStream.range(0, registers).forEach(i -> this.addressesValues.add(Optional.empty()));
    }

    @Override
    public LevelBuilderImpl addAllowedInstruction(final Class<? extends Instruction> instruction) {
        this.allowedInstructions.add(Objects.requireNonNull(instruction));
        return this;
    }

    @Override
    public LevelBuilderImpl addToSolution(final Instruction solution) {
        this.solution.add(Objects.requireNonNull(solution));
        return this;
    }

    @Override
    public LevelBuilderImpl addValueToAddress(final Value value, final int index) {
        this.addressesValues.set(index, Optional.of(value));
        return this;
    }

    @Override
    public Level build() {
        if (this.alreadyBuilt) {
            throw new UnsupportedOperationException("Can't build twice with the same Builder");
        }
        this.alreadyBuilt = true;
        return new LevelImpl(this.title, this.allowedInstructions, this.solution, this.addressesValues,
                this.inputGenerator);
    }

    private InputGenerator initializeInputGenerator(final InputType inputType) {
        switch (inputType) {
        case RANDOM_NATURALS:
            return new RandomNaturalsGenerator();
        default:
            throw new IllegalArgumentException("Can't have that input type");
        }
    }
}