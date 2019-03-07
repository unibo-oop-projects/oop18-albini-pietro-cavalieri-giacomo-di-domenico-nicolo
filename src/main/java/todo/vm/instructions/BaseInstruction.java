package todo.vm.instructions;

import todo.utils.Identifiable;
import todo.utils.UniqueId;
import todo.utils.UniqueIdGenerator;


public abstract class BaseInstruction implements Identifiable, Instruction {
    private final UniqueId id;

    public BaseInstruction() {
        this.id = UniqueIdGenerator.getInstance().next();
    }

    @Override
    public UniqueId getId() {
        return this.id;
    }
}
