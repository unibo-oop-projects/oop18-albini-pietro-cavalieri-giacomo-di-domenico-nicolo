package todo.level.parser;

import todo.level.inputs.InputGenerator;
import todo.level.inputs.RandomNaturalsGenerator;
import todo.level.inputs.ZeroTerminatedNumbersGenerator;
import todo.level.inputs.ZeroTerminatedStringsGenerator;

/**
 * This enumeration contains all of the possible types of {@link InputGenerator}
 * with a reference to an instance of each generator. It is used by the parser
 * to slim the search for the matching {@link InputGenerator} while parsing.
 */
public enum InputType {

    RANDOM_NATURALS(new RandomNaturalsGenerator()),
    ZERO_TERMINATED_NUMBERS(new ZeroTerminatedNumbersGenerator()),
    ZERO_TERMINATED_STRINGS(new ZeroTerminatedStringsGenerator());

    private final InputGenerator generator;

    private InputType(final InputGenerator generator) {
        this.generator = generator;
    }

    public InputGenerator getGenerator() {
        return this.generator;
    }
}
