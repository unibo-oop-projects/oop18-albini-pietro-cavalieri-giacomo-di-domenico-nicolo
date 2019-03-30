package todo.events;

public class WrongOutputEvent implements Event {

    @Override
    public String getMessage() {
        return "The output is not as expected!";
    }
}
