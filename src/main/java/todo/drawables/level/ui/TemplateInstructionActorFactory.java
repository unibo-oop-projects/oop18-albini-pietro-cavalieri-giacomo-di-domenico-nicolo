package todo.drawables.level.ui;

import java.util.List;
import java.util.function.Supplier;

import com.badlogic.gdx.graphics.g2d.NinePatch;

import todo.vm.instructions.Add;
import todo.vm.instructions.CopyFrom;
import todo.vm.instructions.CopyTo;
import todo.vm.instructions.Decr;
import todo.vm.instructions.Incr;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.JumpNegative;
import todo.vm.instructions.JumpZero;
import todo.vm.instructions.Output;
import todo.vm.instructions.Sub;

public final class TemplateInstructionActorFactory extends BaseInstructionActorFactory<InstructionActor> {
    public TemplateInstructionActorFactory(final float width) {
        super(width);
    }

    @Override
    public void addSuppliers(final List<Supplier<InstructionActor>> factoryMap, final float width) {
        factoryMap.add(createInstructionActor(Input.class, UIConstants.GREEN_BUTTON_PATCH, "Input", width));
        factoryMap.add(createInstructionActor(Output.class, UIConstants.GREEN_BUTTON_PATCH, "Output", width));
        factoryMap.add(createInstructionActor(CopyFrom.class, UIConstants.RED_BUTTON_PATCH, "CopyFrom", width));
        factoryMap.add(createInstructionActor(CopyTo.class, UIConstants.RED_BUTTON_PATCH, "CopyTo", width));
        factoryMap.add(createInstructionActor(Add.class, UIConstants.BROWN_BUTTON_PATCH, "Add", width));
        factoryMap.add(createInstructionActor(Sub.class, UIConstants.BROWN_BUTTON_PATCH, "Sub", width));
        factoryMap.add(createInstructionActor(Incr.class, UIConstants.BROWN_BUTTON_PATCH, "Incr", width));
        factoryMap.add(createInstructionActor(Decr.class, UIConstants.BROWN_BUTTON_PATCH, "Decr", width));
        factoryMap.add(createInstructionActor(Jump.class, UIConstants.BLUE_BUTTON_PATCH, "Jump", width));
        factoryMap.add(createInstructionActor(JumpZero.class, UIConstants.BLUE_BUTTON_PATCH, "Jump if zero", width));
        factoryMap.add(createInstructionActor(JumpNegative.class, UIConstants.BLUE_BUTTON_PATCH, "Jump if neg", width));

    }

    private Supplier<InstructionActor> createInstructionActor(final Class<? extends Instruction> instructionClass,
            final NinePatch buttonPatch, final String text, final float width) {
        return () -> new TemplateInstructionActor(instructionClass, buttonPatch, UIConstants.ARIAL_FILE, text, width);
    }
}
