package todo.vm;

/**
 * This class represents an action executed by the VM. It can be used to then
 * animate that action.
 */
public final class Action {
    private final ActionKind kind;
    private final Integer memoryAddress;

    private Action(final ActionKind kind, final Integer memoryAddress) {
        this.kind = kind;
        this.memoryAddress = memoryAddress;
    }

    /**
     * @return an Action representing nothing
     */
    public static Action none() {
        return new Action(ActionKind.NONE, null);
    }

    /**
     * @return an Action representing a value being picked up from the input
     */
    public static Action pickInput() {
        return new Action(ActionKind.PICK_INPUT, null);
    }

    /**
     * @return an Action representing a value being dropped on the output
     */
    public static Action dropOutput() {
        return new Action(ActionKind.DROP_OUTPUT, null);
    }

    /**
     * @return an Action representing the currently held value being dropped
     */
    public static Action dropMainHand() {
        return new Action(ActionKind.DROP_MAIN_HAND, null);
    }

    /**
     * @return an Action representing a memory address being located
     */
    public static Action locateMemoryAddress(final int address) {
        return new Action(ActionKind.LOCATE_MEMORY_ADDRESS, address);
    }

    /**
     * @return an Action representing a memory address being copied to the hand
     */
    public static Action copyFrom(final int address) {
        return new Action(ActionKind.COPY_FROM, address);
    }

    /**
     * @return an Action representing the hand being copied to the memory address
     */
    public static Action copyTo(final int address) {
        return new Action(ActionKind.COPY_TO, address);
    }

    /**
     * @return an Action representing adding the memory address to the hand
     */
    public static Action add(final int address) {
        return new Action(ActionKind.ADD, address);
    }

    /**
     * @return an Action representing subtracting the memory address from the hand
     */
    public static Action sub(final int address) {
        return new Action(ActionKind.SUB, address);
    }

    /**
     * @return an Action representing incrementing the content of a memory address
     */
    public static Action incr(final int address) {
        return new Action(ActionKind.INCR, address);
    }

    /**
     * @return an Action representing decrementing the content of a memory address
     */
    public static Action decr(final int address) {
        return new Action(ActionKind.DECR, address);
    }

    /**
     * @return the ActionKind representing the action
     */
    public ActionKind getKind() {
        return this.kind;
    }

    /**
     * @return the memory address associated with this action
     * @throws IllegalStateException if the action doesn't carry a memory address
     */
    public int getMemoryAddress() {
        if (this.memoryAddress == null) {
            throw new IllegalStateException("the action " + toString() + " doesn't have a memory address");
        }
        return this.memoryAddress;
    }

    @Override
    public boolean equals(final Object other) {
        return other != null && other instanceof Action && ((Action) other).kind == this.kind
                && ((Action) other).memoryAddress == this.memoryAddress;
    }

    @Override
    public String toString() {
        if (this.memoryAddress == null) {
            return this.kind.name();
        } else {
            return this.kind.name() + "(" + this.memoryAddress + ")";
        }
    }
}
