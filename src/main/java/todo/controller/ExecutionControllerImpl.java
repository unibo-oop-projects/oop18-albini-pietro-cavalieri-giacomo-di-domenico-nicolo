package todo.controller;

import java.util.List;

import todo.utils.Checks;
import todo.vm.Action;
import todo.vm.Value;
import todo.vm.Vm;
import todo.vm.exceptions.VmRuntimeException;

public class ExecutionControllerImpl implements ExecutionController {
    private final Vm vm;
    private boolean stopped;

    public ExecutionControllerImpl(final Vm vm) {
        this.vm = vm;
        this.stopped = false;
    }

    @Override
    public Action step() {
        Checks.require(!this.stopped, new IllegalStateException());
        if (this.stopped) {
            throw new IllegalStateException();
        }
        try {
            return this.vm.step();
        } catch (final VmRuntimeException e) {
            // TODO: hadle the Vm exceptions
            throw new UnsupportedOperationException();
        }
    }

    @Override
    public void stop() {
        this.stopped = true;
    }

    @Override
    public List<Value> getOutput() {
        return this.vm.getOutput();
    }

    @Override
    public boolean hasFinished() {
        return this.vm.hasFinished();
    }

}
