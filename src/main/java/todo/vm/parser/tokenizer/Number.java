package todo.vm.parser.tokenizer;

/**
 * A number is a {@link Token} containing an integer.
 */
public class Number extends BaseToken<Integer> {
    public Number(final int number) {
        super(number);
    }

    @Override
    public boolean equals(final Object other) {
        return other instanceof Number && ((Number) other).getContent().equals(getContent());
    }

    @Override
    public String toString() {
        return "NUMBER(" + getContent() + ")";
    }
}
