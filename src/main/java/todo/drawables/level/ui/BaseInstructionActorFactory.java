package todo.drawables.level.ui;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Supplier;

import todo.utils.Checks;
import todo.vm.instructions.Instruction;

/**
 * This abstract class implements the base behavior of an instruction actor
 * factory, which creates the corresponding actor given the associated
 * instruction class name.
 *
 * @param <I> is the type of button that will be created
 */
public abstract class BaseInstructionActorFactory<I extends InstructionActor> implements InstructionActorFactory<I> {
    private final Map<Class<? extends Instruction>, Supplier<List<I>>> suppliersMap;
    private final InstructionActorStyling styling;

    /**
     * Create a new base factory with the given styling.
     *
     * @param width is the width of the generated buttons
     * @param styling is the styling of the buttons
     */
    public BaseInstructionActorFactory(final float width, final InstructionActorStyling styling) {
        this.suppliersMap = new HashMap<>();
        this.styling = styling;
    }

    @Override
    public final List<I> fromInstruction(final Class<? extends Instruction> instruction) {
        Checks.require(this.suppliersMap.containsKey(instruction), NoSuchElementException.class,
                "The required instruction is missing from the factory");
        return this.suppliersMap.get(instruction).get();
    }

    /**
     * Add a supplier to the factory.
     *
     * @param instructionClass is the class of the instruction associated to the
     *            supplier
     * @param supplier is the supplier that will generate the button
     */
    protected final void addSupplier(final Class<? extends Instruction> instructionClass,
            final Supplier<List<I>> supplier) {
        this.suppliersMap.put(instructionClass, supplier);
    }

    /**
     * @return the button styling specified when creating the factory
     */
    protected final InstructionActorStyling getStyling() {
        return this.styling;
    }
}
