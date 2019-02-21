package todo.vm;

/**
 * This interface contains the methods used by microinstructions to alter the
 * internal state of the VM. Implementations of it are only available to
 * microinstructions, and it's not supposed to be used outside of the VM.
 */
public interface VmState {
    /**
     * Get the value of an internal VM register.
     *
     * @param register the register name
     * @return the value contained in the register
     */
    public Value getRegister(Register register);

    /**
     * Set the value of an internal VM register.
     *
     * @param register the register name
     * @param value    the new register value
     */
    public void setRegister(Register register, Value value);

    /**
     * Get the next input value.
     *
     * @return a Value from the input
     */
    public Value getInput();

    /**
     * Add a value to the output.
     *
     * @param value the new output value
     */
    public void addOutput(Value value);

    /**
     * Terminate the execution of the program.
     */
    public void endProgram();
}
