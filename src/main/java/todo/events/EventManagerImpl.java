package todo.events;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

public class EventManagerImpl implements EventManager {
    private final Map<Class<? extends Event>, List<Consumer<? extends Event>>> handlers;

    public EventManagerImpl() {
        this.handlers = new LinkedHashMap<>();
    }

    @Override
    public <T extends Event> void listen(final Class<T> type, final Consumer<T> handler) {
        this.handlers.putIfAbsent(type, new ArrayList<>());
        this.handlers.get(type).add(handler);
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T extends Event> void dispatch(final T event) {
        if (this.handlers.containsKey(Objects.requireNonNull(event).getClass())) {
            this.handlers.get(event.getClass()).forEach(handler -> ((Consumer<T>) handler).accept(event));
        }
    }

}
