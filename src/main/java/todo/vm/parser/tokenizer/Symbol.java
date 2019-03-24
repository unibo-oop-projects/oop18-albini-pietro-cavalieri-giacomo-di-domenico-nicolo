package todo.vm.parser.tokenizer;

/**
 * A symbol is a {@link Token} containing a {@link SymbolKind}.
 */
public class Symbol implements Token<SymbolKind> {
    private final SymbolKind kind;

    public Symbol(final SymbolKind kind) {
        this.kind = kind;
    }

    @Override
    public SymbolKind getContent() {
        return this.kind;
    }

    @Override
    public boolean equals(final Object other) {
        return other instanceof Symbol && ((Symbol) other).kind == this.kind;
    }

    @Override
    public String toString() {
        return "SYMBOL(" + this.kind.name() + ")";
    }
}
