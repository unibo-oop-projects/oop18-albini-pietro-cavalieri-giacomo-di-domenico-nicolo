package todo.vm.parser;

public class ParserException extends RuntimeException {
    private static final long serialVersionUID = 420732563113112073L;

    public ParserException() {
        super();
    }

    public ParserException(final String message) {
        super(message);
    }
}
