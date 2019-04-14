package todo.events;

public class ParsingErrorEvent implements Event {
    @Override
    public String getMessage() {
        return "An error occurred while parsing the program!";
    }
}
