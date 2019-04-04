package todo.drawables.level.ui;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

import todo.vm.instructions.Add;
import todo.vm.instructions.CopyFrom;
import todo.vm.instructions.CopyTo;
import todo.vm.instructions.Decr;
import todo.vm.instructions.Incr;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.JumpInstruction;
import todo.vm.instructions.JumpNegative;
import todo.vm.instructions.JumpZero;
import todo.vm.instructions.Output;
import todo.vm.instructions.Sub;

/**
 * This class represents the factory responsible for creating the actors that
 * represent the program in the VM.
 */
public class ProgramInstructionActorFactory extends BaseInstructionActorFactory<ProgramInstructionActor> {
    private int currentJumpLabel = 1;
    private final float width;
    private final List<Integer> addressSpace;

    /**
     * Create a new program instruction actor factory with the given styling.
     *
     * @param width is the width of the generated buttons
     * @param styling is the styling of the buttons
     * @param addressSpace is a list of possible valid memory addresses
     */
    public ProgramInstructionActorFactory(final float width, final InstructionActorStyling styling,
            final List<Integer> addressSpace) {
        super(styling);
        this.width = width;
        this.addressSpace = Objects.requireNonNull(addressSpace);
        simple(() -> new Input(), Input.class);
        simple(() -> new Output(), Output.class);
        addressable(a -> new CopyFrom(a), CopyFrom.class);
        addressable(a -> new CopyTo(a), CopyTo.class);
        addressable(a -> new Add(a), Add.class);
        addressable(a -> new Sub(a), Sub.class);
        addressable(a -> new Incr(a), Incr.class);
        addressable(a -> new Decr(a), Decr.class);
        jump(() -> new Jump(), Jump.class);
        jump(() -> new JumpZero(), JumpZero.class);
        jump(() -> new JumpNegative(), JumpNegative.class);
    }

    private void simple(final Supplier<Instruction> instructionSupplier,
            final Class<? extends Instruction> instructionClass) {
        final Supplier<List<ProgramInstructionActor>> supplier = () -> Arrays.asList(new SimpleProgramInstructionActor(
                instructionSupplier.get(), super.getStyling().patchFromClass(instructionClass),
                super.getStyling().nameFromClass(instructionClass), this.width));
        super.addSupplier(instructionClass, supplier);
    }

    private void addressable(final Function<Integer, Instruction> instructionFunction,
            final Class<? extends Instruction> instructionClass) {
        final Supplier<List<ProgramInstructionActor>> supplier = () -> Arrays.asList(
                new AddressableProgramInstructionActorImpl(instructionFunction,
                        super.getStyling().patchFromClass(instructionClass),
                        super.getStyling().nameFromClass(instructionClass), this.width, 0, this.addressSpace));
        super.addSupplier(instructionClass, supplier);
    }

    private void jump(final Supplier<JumpInstruction> instructionSupplier,
            final Class<? extends JumpInstruction> instructionClass) {
        final Supplier<List<ProgramInstructionActor>> supplier = () -> {
            final JumpProgramInstructionActor actor = new JumpProgramInstructionActorImpl(instructionSupplier.get(),
                    super.getStyling().patchFromClass(instructionClass),
                    super.getStyling().nameFromClass(instructionClass), this.currentJumpLabel++, this.width);
            return Arrays.asList(actor, actor.getTarget());
        };
        super.addSupplier(instructionClass, supplier);
    }
}
