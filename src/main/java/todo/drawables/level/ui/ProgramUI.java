package todo.drawables.level.ui;

import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop;

import todo.utils.Disposable;

/**
 * This interface represents the program UI.
 */
public interface ProgramUI extends Disposable {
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
