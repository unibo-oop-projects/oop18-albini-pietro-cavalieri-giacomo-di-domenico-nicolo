package todo.drawables.level.ui;

import com.badlogic.gdx.graphics.g2d.NinePatch;

import todo.vm.instructions.Instruction;

/**
 * This class represents a simple program instruction actor, with no particular
 * behavior.
 */
public class SimpleProgramInstructionActor extends BaseInstructionActor implements ProgramInstructionActor {
    private final Instruction instruction;

    SimpleProgramInstructionActor(final Instruction instruction, final NinePatch image, final String text,
            final float width) {
        super(instruction.getClass(), image, UIConstants.ARIAL_FILE, text, width);
        this.instruction = instruction;
    }

    @Override
    public InstructionActor copy() {
        return new SimpleProgramInstructionActor(this.instruction, super.getImage(), super.getText(), super.getWidth());
    }

    @Override
    public Instruction getInstruction() {
        return this.instruction;
    }
}
