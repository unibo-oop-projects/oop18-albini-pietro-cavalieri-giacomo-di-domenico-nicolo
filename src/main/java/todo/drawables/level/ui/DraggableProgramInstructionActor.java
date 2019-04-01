package todo.drawables.level.ui;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Payload;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Source;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Target;

import todo.vm.instructions.Instruction;

/**
 * This class represents a draggable {@link ProgramInstructionActor} as a
 * decorator. This decorator handles the logic for adding, moving and removing
 * program instructions via drag and drop.
 */
public class DraggableProgramInstructionActor implements ProgramInstructionActor {
    private final ProgramInstructionActor actor;
    private final ProgramUI programUI;
    private final Source dragSource;
    private Target dropTarget;
    private InstructionActorFactory<ProgramInstructionActor> actorFactory;

    /**
     * Decorate the specified {@link ProgramInstructionActor} and make it draggable.
     * 
     * @param actor is the actor to be decorated
     * @param programUI is the program UI that holds the program actor container and
     *            the drag and drop
     * @param actorFactory is the factory that will generate the buttons to be added
     *            if necessary
     */
    public DraggableProgramInstructionActor(final ProgramInstructionActor actor, final ProgramUI programUI,
            final InstructionActorFactory<ProgramInstructionActor> actorFactory) {
        this.actor = actor;
        this.programUI = programUI;
        this.actorFactory = actorFactory;
        this.dragSource = new Source(actor.getActor()) {
            @Override
            public Payload dragStart(final InputEvent event, final float x, final float y, final int pointer) {
                final Payload payload = new Payload();
                payload.setDragActor(actor.getActor());
                payload.setObject(new DragPayload(actor.getInstructionClass(),
                        Optional.of(DraggableProgramInstructionActor.this)));
                return payload;
            }

            @Override
            public void dragStop(final InputEvent event, final float x, final float y, final int pointer,
                    final Payload payload, final Target target) {
                final DragPayload dragPayload = (DragPayload) payload.getObject();
                if (target == null) {
                    // Delete
                    programUI.getProgramInstructionActorContainer().delete(dragPayload.getProgramActor().get());
                }
            }
        };
        this.dropTarget = new Target(actor.getActor()) {
            @Override
            public boolean drag(final Source source, final Payload payload, final float x, final float y,
                    final int pointer) {
                return true;
            }

            @Override
            public void drop(final Source source, final Payload payload, final float x, final float y,
                    final int pointer) {
                final DragPayload dragPayload = (DragPayload) payload.getObject();
                final int currentPosition = programUI.getProgramInstructionActorContainer()
                                                     .getPosition(DraggableProgramInstructionActor.this);
                System.out.println(currentPosition);
                if (dragPayload.getProgramActor().isPresent()) {
                    // Move
                    programUI.getProgramInstructionActorContainer()
                             .move(dragPayload.getProgramActor().get(), currentPosition);
                } else {
                    // Add
                    final List<ProgramInstructionActor> actors = actorFactory.fromInstruction(
                            dragPayload.getInstructionClass())
                                                                             .stream()
                                                                             .map(a -> new DraggableProgramInstructionActor(
                                                                                     a,
                                                                                     DraggableProgramInstructionActor.this.programUI,
                                                                                     DraggableProgramInstructionActor.this.actorFactory))
                                                                             .collect(Collectors.toList());
                    programUI.getProgramInstructionActorContainer().addGroup(actors, currentPosition + 1);
                }
            }
        };
        this.programUI.getDragAndDrop().addSource(this.dragSource);
        this.programUI.getDragAndDrop().addTarget(this.dropTarget);
    }

    @Override
    public Instruction getInstruction() {
        return this.actor.getInstruction();
    }

    @Override
    public Actor getActor() {
        return this.actor.getActor();
    }

    @Override
    public Class<? extends Instruction> getInstructionClass() {
        return this.actor.getInstructionClass();
    }

    @Override
    public void dispose() {
        this.programUI.getDragAndDrop().removeSource(this.dragSource);
        this.programUI.getDragAndDrop().removeTarget(this.dropTarget);
        this.actor.dispose();
    }

    @Override
    public InstructionActor copy() {
        return new DraggableProgramInstructionActor(this.actor, this.programUI, this.actorFactory);
    }
}
