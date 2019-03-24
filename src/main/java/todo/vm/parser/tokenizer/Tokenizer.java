package todo.vm.parser.tokenizer;

import java.util.Iterator;
import java.util.function.Predicate;

import todo.utils.Checks;
import todo.vm.parser.ParserException;

/**
 * The tokenizer transforms the input string into multiple {@link Token}. This
 * is done to simplify the parsing step by working on an higher level
 * representation, designed to be easily consumed by the parser.
 */
public class Tokenizer implements Iterator<Token<?>> {
    private final String input;
    private int cursor;

    public Tokenizer(final String input) {
        this.input = input;
        this.cursor = 0;
    }

    @Override
    public boolean hasNext() {
        return this.cursor < this.input.length();
    }

    @Override
    public Token<?> next() {
        skip(this::isWhitespace);
        if (hasNext() && this.input.charAt(this.cursor) == '#') {
            // Skip all the chars until a newline when a comment is encountered
            skip(chr -> chr != '\n');
        }
        if (!hasNext()) {
            return new Symbol(SymbolKind.END_OF_INPUT);
        }
        final char current = this.input.charAt(this.cursor);
        switch (current) {
        case '\n':
            this.cursor++;
            return new Symbol(SymbolKind.NEW_LINE);
        case ':':
            this.cursor++;
            return new Symbol(SymbolKind.COLON);
        }
        if (isDigit(current)) {
            final int num = Integer.parseInt(collect(this::isDigit));
            expectSeparator("number");
            return new Number(num);
        }
        if (isAlpha(current)) {
            final String keyword = collect(this::isAlpha);
            expectSeparator("word");
            return new Keyword(keyword);
        }
        throw new ParserException("Unexpected input: " + current);
    }

    private void skip(final Predicate<Character> predicate) {
        while (hasNext() && predicate.test(this.input.charAt(this.cursor))) {
            this.cursor++;
        }
    }

    private String collect(final Predicate<Character> predicate) {
        final StringBuilder buffer = new StringBuilder();
        char current = this.input.charAt(this.cursor);
        while (hasNext() && predicate.test(current)) {
            buffer.append(current);
            this.cursor++;
            if (!hasNext()) {
                break;
            }
            current = this.input.charAt(this.cursor);
        }
        return buffer.toString();
    }

    private void expectSeparator(final String what) {
        if (this.cursor >= this.input.length()) {
            // The end of the input is considered a valid whitespace
            return;
        }
        final char current = this.input.charAt(this.cursor);
        Checks.require(isWhitespace(current) || current == '\n' || current == ':' || current == '#',
                ParserException.class, "expected a space after a " + what);
    }

    private boolean isWhitespace(final char chr) {
        return chr == ' ' || chr == '\r' || chr == '\t';
    }

    private boolean isDigit(final char chr) {
        return chr >= '0' && chr <= '9';
    }

    private boolean isAlpha(final char chr) {
        return (chr >= 'A' && chr <= 'Z') || (chr >= 'a' && chr <= 'z') || isDigit(chr);
    }
}
