package todo.rooms;

import java.io.IOException;

import com.badlogic.gdx.Screen;

import todo.controller.ControllerImpl;
import todo.controller.LevelController;
import todo.drawables.level.ui.ProgramInstructionActor;

public class RoomControllerImpl implements RoomController {
    private LevelController lvl;

    public RoomControllerImpl() {
        try {
            this.lvl = new ControllerImpl().loadLevel("Zero Terminated Sum");
        } catch (final IOException e) {
            return;
        }
    }

    @Override
    public Room getRoom() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public LevelController getLevelController() {
        return this.lvl;
    }

    @Override
    public Screen getRoomScreen() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void onAddProgramInstructionActor(final ProgramInstructionActor actor, final int position) {
        System.out.println("Added " + actor.getInstruction() + " to " + position);
    }

    @Override
    public void onMoveProgramInstructionActor(final ProgramInstructionActor actor, final int newPosition) {
        System.out.println("Moved " + actor.getInstruction() + " to " + newPosition);
    }

    @Override
    public void onDeleteProgramInstructionActor(final ProgramInstructionActor actor) {
        System.out.println("Deleted " + actor.getInstruction());
    }

}
