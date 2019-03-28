package todo.vm.parser;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import todo.utils.Checks;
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
        private final Map<String, Instruction> jumpTargets;

        private State(final String input) {
            this.tokens = new PeekableIteratorImpl<>(new Tokenizer(input));
            this.jumpTargets = new HashMap<>();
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
            if (eat(Symbol.class, SymbolKind.COLON)) {
                return new DummyTarget(name);
            } else if (ParserImpl.this.instructionsTable.containsKey(name)) {
                return ParserImpl.this.instructionsTable.get(name).apply(this);
            } else {
                throw new ParserException("unknown instruction: " + name);
            }
        }

        private int parseAddress() {
            return expect(Number.class);
        }

        private Instruction prepareJump(final JumpInstruction jump) {
            final String target = expect(Keyword.class);
            Checks.require(!this.jumpTargets.containsKey(target), ParserException.class,
                    "duplicate jump target: " + target);
            this.jumpTargets.put(target, jump.getTarget());
            return jump;
        }

        private void replaceDummyTargets(final List<Instruction> instructions) {
            // A c-style for is used here because the list is changed inside the loop
            for (int i = 0; i < instructions.size(); i++) {
                final Instruction instr = instructions.get(i);
                if (instr instanceof DummyTarget) {
                    final String target = ((DummyTarget) instr).target;
                    Checks.require(this.jumpTargets.containsKey(target), ParserException.class,
                            "unused jump target: " + target);
                    instructions.set(i, this.jumpTargets.remove(target));
                }
            }
            Checks.require(this.jumpTargets.isEmpty(), ParserException.class, "some jumps point to nothing");
        }

        @SuppressWarnings("unchecked")
        private <T> T expect(final Class<? extends Token<T>> type) {
            final Token<?> next = this.tokens.next();
            if (type.isInstance(next)) {
                // The cast is safe since the type was checked at runtime.
                return ((Token<T>) next).getContent();
            } else {
                throw new ParserException("Expected token " + type.getName() + ", found " + next.toString());
            }
        }

        private <T> void expect(final Class<? extends Token<T>> type, final T content) {
            final T next = expect(type);
            if (!next.equals(content)) {
                throw new ParserException("Expected token " + type.getName() + " with content " + content.toString()
                        + ", found content " + next.toString());
            }
        }

        @SuppressWarnings("unchecked")
        private <T> boolean eat(final Class<? extends Token<T>> type, final T content) {
            final Token<?> peek = this.tokens.peek();
            // The cast is safe since the type was checked at runtime.
            if (type.isInstance(peek) && ((Token<T>) peek).getContent().equals(content)) {
                this.tokens.next();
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

        private DummyTarget(final String target) {
            this.target = target;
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
