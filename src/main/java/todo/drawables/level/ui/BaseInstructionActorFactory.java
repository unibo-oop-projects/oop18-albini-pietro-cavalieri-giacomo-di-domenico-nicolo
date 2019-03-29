package todo.drawables.level.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import todo.vm.instructions.Instruction;

public abstract class BaseInstructionActorFactory<I extends InstructionActor> implements InstructionActorFactory<I> {
    private final Map<Class<? extends Instruction>, Supplier<I>> suppliersMap;
    private final List<Supplier<I>> suppliersList;
    private final float width;

    public BaseInstructionActorFactory(final float width) {
        this.suppliersList = new ArrayList<>();
        this.width = width;
        this.addSuppliers(this.suppliersList, this.width);
        this.suppliersMap = this.suppliersList.stream()
                                              .collect(Collectors.toMap(e -> e.get().getInstructionClass(), e -> e));
    }

    @Override
    public I fromInstruction(final Class<? extends Instruction> instruction) {
        return this.suppliersMap.get(instruction).get();
    }

    @Override
    public List<I> getAll() {
        return suppliersList.stream()
                            .map(s -> s.get())
                            .collect(Collectors.toList());
    }

    public abstract void addSuppliers(List<Supplier<I>> suppliersList, final float width);
}
