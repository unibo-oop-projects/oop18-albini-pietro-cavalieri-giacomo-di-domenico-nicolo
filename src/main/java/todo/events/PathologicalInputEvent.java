package todo.events;

import java.util.List;

import todo.vm.Value;

/**
 * En event thrown whenever a program written by the user solves the level with
 * a specific input but fails with other inputs, an input that caused the
 * problem to fail is available through the method {@link #getInput()}
 */
public class PathologicalInputEvent implements Event {
    private final List<Value> patologicalInput;

    public PathologicalInputEvent(final List<Value> input) {
        this.patologicalInput = input;
    }

    @Override
    public String getMessage() {
        return "Il programma non funziona con tutti gli input!";
    }

    public List<Value> getInput() {
        return this.patologicalInput;
    }
}
