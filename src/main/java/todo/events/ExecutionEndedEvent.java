package todo.events;

public class ExecutionEndedEvent implements Event {
    @Override
    public String getMessage() {
        return "The execution has stopped";
    }
}
