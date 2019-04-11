package todo.drawables.level.ui;

import com.badlogic.gdx.scenes.scene2d.ui.Image;

import todo.utils.UIConstants;

/**
 * This internal use only class places every instruction actor that is dropped
 * to the end of the program.
 */
class LastBoundsDropZone extends BaseBoundsDropZone {
    /**
     * Create a drop zone with a transparent image.
     *
     * @param programUI is the program UI instance
     * @param width is the width of the zone
     * @param height is the height of the zone
     */
    public LastBoundsDropZone(final ProgramUI programUI, final float width, final float height) {
        this(programUI, new Image(UIConstants.TRANSPARENT_PATCH), width, height);
    }

    /**
     * Create a drop zone with the specified image.
     *
     * @param programUI is the program UI instance
     * @param image is the image of the zone
     * @param width is the width of the zone
     * @param height is the height of the zone
     */
    public LastBoundsDropZone(final ProgramUI programUI, final Image image, final float width, final float height) {
        super(programUI, image, width, height, () -> programUI.getProgramInstructionActorContainer().getSize(),
                () -> programUI.getProgramInstructionActorContainer().getSize() - 1);
    }
}
