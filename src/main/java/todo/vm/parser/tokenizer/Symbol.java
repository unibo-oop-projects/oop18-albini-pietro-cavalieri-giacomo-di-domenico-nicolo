package todo.vm.parser.tokenizer;

/**
 * A symbol is a {@link Token} containing a {@link SymbolKind}.
 */
public class Symbol extends BaseToken<SymbolKind> {
    public Symbol(final SymbolKind kind) {
        super(kind);
    }

    @Override
    public boolean equals(final Object other) {
        return other instanceof Symbol && ((Symbol) other).getContent().equals(getContent());
    }

    @Override
    public String toString() {
        return "SYMBOL(" + getContent().name() + ")";
    }
}
