package todo.vm;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumMap;
import java.util.List;
import java.util.Optional;

public class DummyVmState implements VmState {
    private final EnumMap<Register, Value> registers;
    private final List<Value> output;
    private Optional<Deque<Value>> input;
    private boolean running;

    public DummyVmState() {
        this.registers = new EnumMap<>(Register.class);
        this.output = new ArrayList<>();
        this.input = Optional.empty();
        this.running = true;
    }

    public void setInput(final List<Value> input) {
        this.input = Optional.of(new ArrayDeque<Value>(input));
    }

    public List<Value> getOutput() {
        return new ArrayList<>(this.output);
    }

    public boolean isRunning() {
        return this.running;
    }

    @Override
    public Value getRegister(final Register register) {
        if (this.registers.containsKey(register)) {
            return this.registers.get(register);
        } else {
            return Value.empty();
        }
    }

    @Override
    public void setRegister(final Register register, final Value value) {
        this.registers.put(register, value);
    }

    @Override
    public Value getInput() {
        if (this.input.isPresent() && this.input.get().size() > 0) {
            return this.input.get().removeFirst();
        } else {
            return Value.empty();
        }
    }

    @Override
    public void addOutput(final Value value) {
        this.output.add(value);
    }

    @Override
    public void endProgram() {
        this.running = false;
    }
}
