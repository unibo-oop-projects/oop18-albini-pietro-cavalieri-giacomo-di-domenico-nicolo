package todo.events;

import java.util.function.Consumer;

/**
 * This interface represents an eventManager used to handle the possible events
 * that could take place in a level of the game.
 */
public interface EventManager {
    /**
     * @param type    the type of the event that needs to be handled
     * @param handler a {@link Consumer} for the event type that will be handled
     */
    <T extends Event> void listen(Class<T> type, Consumer<T> handler);

    /**
     * @param event an {@link Event} that took place and has to be handled by the
     *              manager
     */
    <T extends Event> void dispatch(T event);
}
