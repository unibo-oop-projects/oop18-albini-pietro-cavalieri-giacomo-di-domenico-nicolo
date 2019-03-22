package todo.controller;

import java.util.List;

import todo.events.EventManager;
import todo.events.ExecutionErrorEvent;
import todo.utils.Checks;
import todo.vm.Action;
import todo.vm.Value;
import todo.vm.Vm;
import todo.vm.exceptions.VmRuntimeException;

public class ExecutionControllerImpl implements ExecutionController {
    private final EventManager eventManager;
    private final Vm vm;
    private boolean stopped;

    ExecutionControllerImpl(final Vm vm, final EventManager eventManager) {
        this.eventManager = eventManager;
        this.vm = vm;
        this.stopped = false;
    }

    @Override
    public Action step() {
        Checks.require(!this.stopped, IllegalStateException.class);
        // TODO: Ci sarebbe un modo migliore di gestirlo? io devo necessariamente
        // impostarlo inizialmente a Action.none() perché altrimenti mi segna un
        // problema quando povo a fare il return dopo il try catch
        Action result = Action.none();
        try {
            result = this.vm.step();
        } catch (final VmRuntimeException e) {
            this.eventManager.dispatch(new ExecutionErrorEvent(e.getMessage()));
        }
        return result;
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
