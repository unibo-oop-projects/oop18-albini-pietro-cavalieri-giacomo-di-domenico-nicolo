package todo.vm.parser.tokenizer;

/**
 * A number is a {@link Token} containing an integer.
 */
public class Number implements Token<Integer> {
    private final int number;

    public Number(final int number) {
        this.number = number;
    }

    @Override
    public Integer getContent() {
        return this.number;
    }

    @Override
    public boolean equals(final Object other) {
        return other instanceof Number && ((Number) other).number == this.number;
    }

    @Override
    public String toString() {
        return "NUMBER(" + this.number + ")";
    }
}
