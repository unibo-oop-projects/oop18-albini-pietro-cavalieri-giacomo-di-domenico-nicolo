package todo.drawables.level.ui;

import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Payload;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Source;

/**
 * This internal use only class represents the delete drop zone, that goes on
 * top of the game itself, allowing instruction dropped here to be deleted
 */
class DeleteDropZone extends BaseDropZone {
    private final ProgramUI programUI;

    /**
     * Create a drop zone that deletes everything that's dropped.
     *
     * @param programUI is the program UI instance
     */
    public DeleteDropZone(final ProgramUI programUI) {
        super(programUI.getDragAndDrop());
        this.programUI = programUI;
    }

    @Override
    protected void onDrop(final Source source, final Payload payload, final float x, final float y, final int pointer) {
        // Check the payload again, then delete the program actor
        final DragPayload dragPayload = (DragPayload) payload.getObject();
        if (dragPayload.getProgramInstructionActor().isPresent()) {
            System.out.println("Delete " + dragPayload.getProgramInstructionActor().get() + " from delete drop zone");
            this.programUI.getProgramInstructionActorContainer().delete(dragPayload.getProgramInstructionActor().get());
            this.programUI.refresh();
        }
    }

    @Override
    protected boolean onDrag(final Source source, final Payload payload, final float x, final float y,
            final int pointer) {
        // Make sure we're deleting only a program instruction actor by checking its
        // payload
        return ((DragPayload) payload.getObject()).getProgramInstructionActor().isPresent();
    }
}
