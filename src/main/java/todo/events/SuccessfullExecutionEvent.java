package todo.events;

public class SuccessfullExecutionEvent implements Event {
    @Override
    public String getMessage() {
        return "Your program is correct!";
    }
}
