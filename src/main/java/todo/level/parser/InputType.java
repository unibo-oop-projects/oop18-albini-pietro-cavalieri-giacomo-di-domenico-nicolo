package todo.level.parser;

import todo.level.inputs.InputGenerator;
import todo.level.inputs.RandomNaturalsGenerator;
import todo.level.inputs.ZeroTerminatedStringsGenerator;

/**
 * Enumeration for all the types of input
 */
public enum InputType {

    RANDOM_NATURALS(new RandomNaturalsGenerator()),
    ZERO_TERMINATED_STRINGS(new ZeroTerminatedStringsGenerator(10));

    private final InputGenerator generator;

    InputType(final InputGenerator generator) {
        this.generator = generator;
    }

    public InputGenerator getGenerator() {
        return null;
    }

}
