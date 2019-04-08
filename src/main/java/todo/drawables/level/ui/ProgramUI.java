package todo.drawables.level.ui;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop;

/**
 * This interface represents the program UI.
 */
public interface ProgramUI {
    /**
     * @return the stage to be drawn
     */
    Stage getStage();

    /**
     * @return the drag and drop utility for handling the draggable actors
     */
    DragAndDrop getDragAndDrop();

    /**
     * @return the container that holds the program actors
     */
    ProgramInstructionActorContainer getProgramInstructionActorContainer();

    /**
     * Refresh the program UI and sync it with the loaded program.
     */
    void refresh();

    /**
     * @return the factory used to generate the template actors for each instruction
     */
    InstructionActorFactory getTemplateActorFactory();

    /**
     * @return the factory used to generate the program actors for each instruction
     */
    ProgramInstructionActorFactory getProgramActorFactory();
}
