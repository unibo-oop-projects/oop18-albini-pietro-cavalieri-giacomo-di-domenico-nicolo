package todo.vm.parser.tokenizer;

/**
 * A keyword is a {@link Token} containing a word.
 */
public class Keyword implements Token<String> {
    private final String keyword;

    public Keyword(final String keyword) {
        this.keyword = keyword;
    }

    @Override
    public String getContent() {
        return this.keyword;
    }

    @Override
    public boolean equals(final Object other) {
        return other instanceof Keyword && ((Keyword) other).keyword.equals(this.keyword);
    }

    @Override
    public String toString() {
        return "KEYWORD(" + this.keyword + ")";
    }
}
