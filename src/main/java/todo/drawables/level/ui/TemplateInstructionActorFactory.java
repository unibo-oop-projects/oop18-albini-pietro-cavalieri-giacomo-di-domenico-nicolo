package todo.drawables.level.ui;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

import org.jooq.lambda.tuple.Tuple2;

import com.badlogic.gdx.graphics.g2d.NinePatch;

import todo.vm.instructions.Instruction;

/**
 * This factory is responsible for making the template instruction actors, that
 * have no program context.
 */
public final class TemplateInstructionActorFactory extends BaseInstructionActorFactory<InstructionActor> {
    /**
     * Create a new template instruction actor factory with the given styling.
     *
     * @param width is the width of the generated buttons
     * @param styling is the styling of the buttons
     */
    public TemplateInstructionActorFactory(final float width, final InstructionActorStyling styling) {
        super(width, styling);
        styling.getInstructionActorOrder()
               .stream()
               .map(c -> new Tuple2<>(c,
                       createInstructionActor(c, styling.patchFromClass(c), styling.nameFromClass(c), width)))
               .forEach(t -> super.addSupplier(t.v1, t.v2));
    }

    private Supplier<List<InstructionActor>> createInstructionActor(final Class<? extends Instruction> instructionClass,
            final NinePatch buttonPatch, final String text, final float width) {
        return () -> Arrays.asList(
                new TemplateInstructionActor(instructionClass, buttonPatch, UIConstants.ARIAL_FILE, text, width));
    }
}
