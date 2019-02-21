package todo.vm;

/**
 * This class represents an action executed by the VM. It can be used to then
 * animate that action.
 */
public class Action {
    private final ActionKind kind;

    private Action(final ActionKind kind) {
        this.kind = kind;
    }

    /**
     * @return an Action representing nothing
     */
    public static Action none() {
        return new Action(ActionKind.NONE);
    }

    /**
     * @return an Action representing a value being picked up from the input
     */
    public static Action pickInput() {
        return new Action(ActionKind.PICK_INPUT);
    }

    /**
     * @return an Action representing a value being dropped on the output
     */
    public static Action dropOutput() {
        return new Action(ActionKind.DROP_OUTPUT);
    }

    /**
     * @return an Action representing the currently held value being dropped
     */
    public static Action dropMainHand() {
        return new Action(ActionKind.DROP_MAIN_HAND);
    }

    /**
     * @return the ActionKind representing the action
     */
    public ActionKind getKind() {
        return this.kind;
    }

    @Override
    public boolean equals(final Object other) {
        return other instanceof Action && ((Action) other).kind == this.kind;
    }

    @Override
    public String toString() {
        return this.kind.name();
    }
}
