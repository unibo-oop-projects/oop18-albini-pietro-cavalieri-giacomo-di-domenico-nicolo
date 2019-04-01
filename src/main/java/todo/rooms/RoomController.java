package todo.rooms;

import com.badlogic.gdx.Screen;

import todo.controller.LevelController;
import todo.drawables.level.ui.ProgramInstructionActor;

public interface RoomController {
    Room getRoom();

    LevelController getLevelController();

    Screen getRoomScreen();

    void onAddProgramInstructionActor(ProgramInstructionActor actor, int position);

    void onMoveProgramInstructionActor(ProgramInstructionActor actor, int newPosition);

    void onDeleteProgramInstructionActor(ProgramInstructionActor actor);
}
