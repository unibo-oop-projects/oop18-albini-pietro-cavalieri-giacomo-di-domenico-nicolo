package todo.drawables.level.ui;

import java.util.Arrays;
import java.util.List;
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

    /**
     * Create a new program instruction actor factory with the given styling.
     *
     * @param width is the width of the generated buttons
     * @param styling is the styling of the buttons
     */
    public ProgramInstructionActorFactory(final float width, final InstructionActorStyling styling) {
        super(width, styling);
        simple(() -> new Input(), Input.class, width);
        simple(() -> new Output(), Output.class, width);
        addressable(a -> new CopyFrom(a), CopyFrom.class, width);
        addressable(a -> new CopyTo(a), CopyTo.class, width);
        addressable(a -> new Add(a), Add.class, width);
        addressable(a -> new Sub(a), Sub.class, width);
        addressable(a -> new Incr(a), Incr.class, width);
        addressable(a -> new Decr(a), Decr.class, width);
        jump(() -> new Jump(), Jump.class, width);
        jump(() -> new JumpZero(), JumpZero.class, width);
        jump(() -> new JumpNegative(), JumpNegative.class, width);
    }

    private void simple(final Supplier<Instruction> instructionSupplier,
            final Class<? extends Instruction> instructionClass, final float width) {
        final Supplier<List<ProgramInstructionActor>> supplier = () -> Arrays.asList(new SimpleProgramInstructionActor(
                instructionSupplier.get(), super.getStyling().patchFromClass(instructionClass),
                super.getStyling().nameFromClass(instructionClass), width));
        super.addSupplier(instructionClass, supplier);
    }

    private void addressable(final Function<Integer, Instruction> instructionFunction,
            final Class<? extends Instruction> instructionClass, final float width) {
        final Supplier<List<ProgramInstructionActor>> supplier = () -> Arrays.asList(
                new AddressableProgramInstructionActorImpl(instructionFunction,
                        super.getStyling().patchFromClass(instructionClass),
                        super.getStyling().nameFromClass(instructionClass), width, 0));
        super.addSupplier(instructionClass, supplier);
    }

    private void jump(final Supplier<JumpInstruction> instructionSupplier,
            final Class<? extends JumpInstruction> instructionClass, final float width) {
        final Supplier<List<ProgramInstructionActor>> supplier = () -> {
            final JumpProgramInstructionActor actor = new JumpProgramInstructionActorImpl(instructionSupplier.get(),
                    super.getStyling().patchFromClass(instructionClass),
                    super.getStyling().nameFromClass(instructionClass), this.currentJumpLabel++, width);
            return Arrays.asList(actor, actor.getTarget());
        };
        super.addSupplier(instructionClass, supplier);
    }
}
