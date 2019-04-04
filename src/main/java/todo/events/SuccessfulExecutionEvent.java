package todo.events;

public class SuccessfulExecutionEvent implements Event {
    @Override
    public String getMessage() {
        return "Your program is correct!";
    }
}
