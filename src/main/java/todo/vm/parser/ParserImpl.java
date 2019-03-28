package todo.vm.parser;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.jooq.lambda.tuple.Tuple2;

import todo.utils.PeekableIterator;
import todo.utils.PeekableIteratorImpl;
import todo.vm.MicrocodeBuilder;
import todo.vm.instructions.Add;
import todo.vm.instructions.BaseInstruction;
import todo.vm.instructions.CopyFrom;
import todo.vm.instructions.CopyTo;
import todo.vm.instructions.Decr;
import todo.vm.instructions.Incr;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.JumpInstruction;
import todo.vm.instructions.JumpNegative;
import todo.vm.instructions.JumpZero;
import todo.vm.instructions.Output;
import todo.vm.instructions.Sub;
import todo.vm.parser.tokenizer.Keyword;
import todo.vm.parser.tokenizer.Number;
import todo.vm.parser.tokenizer.Symbol;
import todo.vm.parser.tokenizer.SymbolKind;
import todo.vm.parser.tokenizer.Token;
import todo.vm.parser.tokenizer.Tokenizer;
import todo.vm.printer.PrinterState;

/**
 * This parser turns a raw string into a list of instructions, if the string
 * contains a valid program.
 */
public class ParserImpl implements Parser {
    private final Map<String, Function<State, Instruction>> instructionsTable;

    /**
     * Create a new instance of the parser.
     */
    public ParserImpl() {
        this.instructionsTable = new HashMap<>();
        this.instructionsTable.put("input", state -> new Input());
        this.instructionsTable.put("output", state -> new Output());
        this.instructionsTable.put("copyfrom", state -> new CopyFrom(state.parseAddress()));
        this.instructionsTable.put("copyto", state -> new CopyTo(state.parseAddress()));
        this.instructionsTable.put("add", state -> new Add(state.parseAddress()));
        this.instructionsTable.put("sub", state -> new Sub(state.parseAddress()));
        this.instructionsTable.put("incr", state -> new Incr(state.parseAddress()));
        this.instructionsTable.put("decr", state -> new Decr(state.parseAddress()));
        this.instructionsTable.put("jump", state -> state.prepareJump(new Jump()));
        this.instructionsTable.put("jumpzero", state -> state.prepareJump(new JumpZero()));
        this.instructionsTable.put("jumpneg", state -> state.prepareJump(new JumpNegative()));
    }

    @Override
    public List<Instruction> parse(final String input) {
        return new State(input).parse(input);
    }

    private class State {
        private final PeekableIterator<Token<?>> tokens;
        private final Map<String, Tuple2<Instruction, Span>> jumpTargets;
        private Span currentSpan;

        private State(final String input) {
            this.tokens = new PeekableIteratorImpl<>(new Tokenizer(input));
            this.jumpTargets = new HashMap<>();
            this.currentSpan = Span.DUMMY;
        }

        private List<Instruction> parse(final String input) {
            final List<Instruction> instructions = new ArrayList<>();
            eatNewlines();
            while (!eat(Symbol.class, SymbolKind.END_OF_INPUT)) {
                instructions.add(parseInstruction());
                if (!eat(Symbol.class, SymbolKind.END_OF_INPUT)) {
                    expect(Symbol.class, SymbolKind.NEW_LINE);
                    eatNewlines();
                }
            }
            replaceDummyTargets(instructions);
            return instructions;
        }

        private Instruction parseInstruction() {
            final String name = expect(Keyword.class);
            final Span span = this.currentSpan;
            if (eat(Symbol.class, SymbolKind.COLON)) {
                return new DummyTarget(name, span.to(this.currentSpan));
            } else if (ParserImpl.this.instructionsTable.containsKey(name)) {
                return ParserImpl.this.instructionsTable.get(name).apply(this);
            } else {
                throw new ParserException("unknown instruction: " + name).withSpan(span);
            }
        }

        private int parseAddress() {
            return expect(Number.class);
        }

        private Instruction prepareJump(final JumpInstruction jump) {
            final String target = expect(Keyword.class);
            if (this.jumpTargets.containsKey(target)) {
                throw new ParserException("duplicate jump target: " + target).withSpan(this.currentSpan)
                                                                             .withSpan(
                                                                                     this.jumpTargets.get(target).v2());
            }
            this.jumpTargets.put(target, new Tuple2<>(jump.getTarget(), this.currentSpan));
            return jump;
        }

        private void replaceDummyTargets(final List<Instruction> instructions) {
            // A c-style for is used here because the list is changed inside the loop
            for (int i = 0; i < instructions.size(); i++) {
                final Instruction instr = instructions.get(i);
                if (instr instanceof DummyTarget) {
                    final DummyTarget dummy = (DummyTarget) instr;
                    if (!this.jumpTargets.containsKey(dummy.target)) {
                        throw new ParserException("unused jump target: " + dummy.target).withSpan(dummy.span);
                    }
                    final Tuple2<Instruction, Span> targetTuple = this.jumpTargets.remove(dummy.target);
                    instructions.set(i, targetTuple.v1());
                }
            }
            if (!this.jumpTargets.isEmpty()) {
                ParserException e = new ParserException("some jumps point to nothing");
                for (final Tuple2<Instruction, Span> tuple : this.jumpTargets.values()) {
                    e = e.withSpan(tuple.v2());
                }
                throw e;
            }
        }

        @SuppressWarnings("unchecked")
        private <T> T expect(final Class<? extends Token<T>> type) {
            final Token<?> next = this.tokens.next();
            if (type.isInstance(next)) {
                this.currentSpan = next.getSpan();
                // The cast is safe since the type was checked at runtime.
                return ((Token<T>) next).getContent();
            } else {
                throw new ParserException(
                        "expected token " + type.getSimpleName() + ", found " + next.toString()).withSpan(
                                next.getSpan());
            }
        }

        private <T> void expect(final Class<? extends Token<T>> type, final T content) {
            final T next = expect(type);
            if (!next.equals(content)) {
                throw new ParserException("expected token " + type.getSimpleName() + " with content "
                        + content.toString() + ", found content " + next.toString()).withSpan(this.currentSpan);
            }
        }

        @SuppressWarnings("unchecked")
        private <T> boolean eat(final Class<? extends Token<T>> type, final T content) {
            final Token<?> peek = this.tokens.peek();
            // The cast is safe since the type was checked at runtime.
            if (type.isInstance(peek) && ((Token<T>) peek).getContent().equals(content)) {
                final Token<?> token = this.tokens.next();
                this.currentSpan = token.getSpan();
                return true;
            }
            return false;
        }

        private void eatNewlines() {
            while (eat(Symbol.class, SymbolKind.NEW_LINE)) {
                // Do nothing.
            }
        }
    }

    private static class DummyTarget extends BaseInstruction {
        private final String target;
        private final Span span;

        private DummyTarget(final String target, final Span span) {
            this.target = target;
            this.span = span;
        }

        @Override
        public void buildMicrocode(final MicrocodeBuilder builder) {
            throw new UnsupportedOperationException("the dummy target from the parser shouldn't have leaked");
        }

        @Override
        public boolean equals(final Object other) {
            return other instanceof DummyTarget && ((DummyTarget) other).target.equals(this.target);
        }

        @Override
        public String generatePrintableString(final PrinterState state) {
            throw new UnsupportedOperationException("the dummy target from the parser shouldn't have leaked");
        }
    }
}
