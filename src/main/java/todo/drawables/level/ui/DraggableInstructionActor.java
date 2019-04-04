package todo.drawables.level.ui;

import java.util.Objects;
import java.util.Optional;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Payload;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Source;

import todo.vm.instructions.Instruction;

/**
 * This class represents a decorator that makes an {@link InstructionActor}
 * draggable. For {@link ProgramInstructionActor}, use the
 * {@link DraggableProgramInstructionActor} decorator, which adds unique
 * features to the button.
 */
public class DraggableInstructionActor implements InstructionActor {
    private final InstructionActor instructionActor;
    private final ProgramUI programUI;
    private final Source dragSource;

    /**
     * Create a new simple draggable instruction actor.
     *
     * @param instructionActor is the instruction actor to be decorated
     * @param dragAndDrop is the drag and drop helper provided by GDX
     */
    public DraggableInstructionActor(final InstructionActor instructionActor, final ProgramUI programUI) {
        this.instructionActor = Objects.requireNonNull(instructionActor);
        this.programUI = Objects.requireNonNull(programUI);
        this.dragSource = new Source(this.instructionActor.getActor()) {
            @Override
            public Payload dragStart(final InputEvent event, final float x, final float y, final int pointer) {
                final Payload payload = new Payload();
                payload.setObject(new DragPayload(instructionActor.getInstructionClass(),
                        Optional.ofNullable(instructionActor instanceof ProgramInstructionActor
                                ? (ProgramInstructionActor) instructionActor
                                : null)));
                payload.setDragActor(instructionActor.copy().getActor());
                return payload;
            }
        };
        this.programUI.getDragAndDrop().addSource(this.dragSource);
    }

    @Override
    public Actor getActor() {
        return this.instructionActor.getActor();
    }

    @Override
    public Class<? extends Instruction> getInstructionClass() {
        return this.instructionActor.getInstructionClass();
    }

    @Override
    public void dispose() {
        this.programUI.getDragAndDrop().removeSource(this.dragSource);
        this.instructionActor.dispose();
    }

    @Override
    public InstructionActor copy() {
        return new DraggableInstructionActor(this.instructionActor.copy(), this.programUI);
    }
}
