package todo.drawables.level.ui;

import com.badlogic.gdx.graphics.g2d.NinePatch;

import todo.vm.instructions.JumpInstruction;

/**
 * This class is the implementation of the {@link JumpProgramInstructionActor}
 * interface.
 */
public class JumpProgramInstructionActorImpl extends BaseInstructionActor implements JumpProgramInstructionActor {
    private final JumpInstruction instruction;
    private final ProgramInstructionActor jumpTarget;
    private final int label;
    private final NinePatch image;

    JumpProgramInstructionActorImpl(final JumpInstruction instruction, final NinePatch image, final String text,
            final int label, final float width) {
        super(instruction.getClass(), image, UIConstants.ARIAL_FILE, String.format("%s [%d]", text, label), width);
        this.instruction = instruction;
        this.label = label;
        this.image = image;
        this.jumpTarget = new SimpleProgramInstructionActor(instruction.getTarget(), image,
                String.format("[%d]", label), width);
    }

    @Override
    public InstructionActor copy() {
        return new JumpProgramInstructionActorImpl(this.instruction, this.image, super.getText(), this.label,
                super.getWidth());
    }

    @Override
    public JumpInstruction getInstruction() {
        return this.instruction;
    }

    @Override
    public ProgramInstructionActor getTarget() {
        return this.jumpTarget;
    }
}
