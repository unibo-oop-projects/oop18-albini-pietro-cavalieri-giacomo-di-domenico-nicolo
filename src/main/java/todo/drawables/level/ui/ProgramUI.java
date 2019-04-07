package todo.drawables.level.ui;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop;

public interface ProgramUI {
    Stage getStage();

    DragAndDrop getDragAndDrop();

    void refresh();

    ProgramInstructionActorContainer getProgramInstructionActorContainer();

    /**
     * @return the factory used to generate the template actors for each instruction
     */
    InstructionActorFactory getTemplateActorFactory();

    /**
     * @return the factory used to generate the program actors for each instruction
     */
    ProgramInstructionActorFactory getProgramActorFactory();
}
