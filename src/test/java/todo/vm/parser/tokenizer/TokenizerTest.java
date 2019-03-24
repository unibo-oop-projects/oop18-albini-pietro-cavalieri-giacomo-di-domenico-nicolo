package todo.vm.parser.tokenizer;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Test;

import todo.vm.parser.ParserException;

public class TokenizerTest {
    private static final Symbol EOI = new Symbol(SymbolKind.END_OF_INPUT);
    private static final Symbol NL = new Symbol(SymbolKind.NEW_LINE);
    private static final Symbol COLON = new Symbol(SymbolKind.COLON);
    private static final Keyword FOO = new Keyword("foo");
    private static final Keyword BAR = new Keyword("bar");

    @Test
    public void testWhitespacesAreSkipped() {
        expect("foo  \t\r  bar", FOO, BAR, EOI);
    }

    @Test
    public void testCommentsAreSkipped() {
        expect("# foo\nbar# baz", NL, BAR, EOI);
    }

    @Test
    public void testEmptyStringIsValid() {
        expect("", EOI);
    }

    @Test
    public void testNewLines() {
        expect("foo\nbar", FOO, NL, BAR, EOI);
    }

    @Test
    public void testColons() {
        expect("foo:bar", FOO, COLON, BAR, EOI);
    }

    @Test
    public void testNumbers() {
        expect("0 1 42 100000", new Number(0), new Number(1), new Number(42), new Number(100000), EOI);
    }

    @Test(expected = ParserException.class)
    public void testNumberWithInvalidEnd() {
        expect("0foo", new Number(0), new Keyword("foo"), EOI);
    }

    @Test
    public void testKeywords() {
        expect("foo bar BAZ", FOO, BAR, new Keyword("BAZ"), EOI);
    }

    @Test(expected = ParserException.class)
    public void testKeywordsWithInvalidEnding() {
        expect("foo!", FOO, EOI);
    }

    private void expect(final String input, final Token<?>... tokens) {
        final Tokenizer tokenizer = new Tokenizer(input);
        final List<Token<?>> result = new ArrayList<>();
        while (true) {
            final Token<?> token = tokenizer.next();
            result.add(token);
            if (token.equals(EOI)) {
                break;
            }
        }
        assertEquals(Arrays.asList(tokens), result);
    }
}
