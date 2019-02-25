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

public class LevelFactoryImpl implements LevelFactory {

    private final String title;
    private final Set<Class<? extends Instruction>> allowedInstructions;
    private final List<Instruction> solution;
    private final List<Optional<Value>> addressValue;
    private final InputGenerator inputGenerator;

    public LevelFactoryImpl(final String title, final int registers, final InputType inputType) {
        checkArgument(registers < 0);
        this.title = Objects.requireNonNull(title);
        this.allowedInstructions = new HashSet<>();
        this.solution = new ArrayList<>();
        this.addressValue = new ArrayList<>();
        this.inputGenerator = initializeInputGenerator(inputType);
        IntStream.range(0, registers).forEach(i -> this.addressValue.add(Optional.empty()));

    }

    @Override
    public LevelFactoryImpl addAllowedInstruction(final Class<? extends Instruction> instruction) {
        this.allowedInstructions.add(Objects.requireNonNull(instruction));
        return this;
    }

    @Override
    public LevelFactoryImpl addToSolution(final Instruction solution) {
        this.solution.add(Objects.requireNonNull(solution));
        return this;
    }

    @Override
    public LevelFactoryImpl addValueToAddress(final Value value, final int index) {
        this.addressValue.set(index, Optional.of(value));
        return this;
    }

    @Override
    public Level build() {
        checkArgument(this.allowedInstructions.isEmpty());
        checkArgument(this.solution.isEmpty());
        this.solution.forEach(instr -> {
            checkArgument(!this.allowedInstructions.contains(instr.getClass()));
        });
        return new LevelImpl(this.title, this.allowedInstructions, this.solution, this.addressValue,
                this.inputGenerator);
    }

    private void checkArgument(final boolean condition) {
        if (condition) {
            throw new IllegalArgumentException();
        }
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