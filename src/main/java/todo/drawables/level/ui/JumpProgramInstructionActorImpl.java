package todo.drawables.level.ui;

import com.badlogic.gdx.graphics.g2d.NinePatch;

import todo.utils.UIConstants;
import todo.vm.instructions.JumpInstruction;

class JumpProgramInstructionActorImpl extends BaseProgramInstructionActor implements JumpProgramInstructionActor {
    private static final String LABEL_FORMAT = "[%d]";
    private static final String INSTRUCTION_WITH_LABEL_FORMAT = "%s " + LABEL_FORMAT;
    private final int label;
    private final ProgramInstructionActor jumpTarget;

    JumpProgramInstructionActorImpl(final JumpInstruction instruction, final ProgramUI programUI, final NinePatch image,
            final String text, final float width, final int label) {
        super(instruction, programUI, image, UIConstants.ARIAL_FILE,
                String.format(INSTRUCTION_WITH_LABEL_FORMAT, text, label), width);
        this.label = label;
        this.jumpTarget = new SimpleProgramInstructionActor(instruction.getTarget(), programUI, image,
                String.format(LABEL_FORMAT, label), width);
    }

    @Override
    public InstructionActor copy() {
        return new JumpProgramInstructionActorImpl((JumpInstruction) super.getInstruction(), super.getProgramUI(),
                super.getImage(), super.getText(), super.getWidth(), this.label);
    }

    @Override
    public ProgramInstructionActor getTarget() {
        return this.jumpTarget;
    }

    @Override
    public int getLabel() {
        return this.label;
    }
}
