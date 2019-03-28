package todo.vm.parser.tokenizer;

import java.util.Objects;

public abstract class BaseToken<T> implements Token<T> {
    private final T content;

    public BaseToken(final T content) {
        this.content = Objects.requireNonNull(content);
    }

    @Override
    public T getContent() {
        return this.content;
    }
}
