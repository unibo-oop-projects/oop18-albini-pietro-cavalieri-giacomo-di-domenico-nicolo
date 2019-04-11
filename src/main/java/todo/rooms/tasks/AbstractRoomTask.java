package todo.rooms.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import todo.controller.ExecutionController;
import todo.entities.tasks.LoopableTask;
import todo.rooms.Room;

public abstract class AbstractRoomTask implements LoopableTask {
    protected final List<LoopableTask> tasks;
    protected final ExecutionController execution;
    private final Room room;

    public AbstractRoomTask(final Room room, final ExecutionController execution) {
        this.tasks = new ArrayList<>();
        this.execution = Objects.requireNonNull(execution);
        this.room = Objects.requireNonNull(room);
    }

    @Override
    public void onInit() {
    }

    @Override
    public abstract void onTick(final float deltaTime);

    @Override
    public void onDestroy() {
    }

    @Override
    public abstract boolean isDone();

    /*
     * final Action action = Action.none(); switch (action.getKind()) { case
     * DROP_MAIN_HAND: this.room.getPlayer().discardHand(); break; case PICK_INPUT:
     * this.room.getPlayer() .getLoopableTaskManager() .add(new
     * Vector2InterpolateTask(this.room.getPlayer().getPosition(),
     * this.room.getInputBelt().getEndPosition(), pos ->
     * this.room.getPlayer().setPosition(pos), CALCOLO VELOCITA,
     * Interpolation.linear)); this.room.getPlayer() .getLoopableTaskManager()
     * .add(null new FloatInterpolateTask(from, to, setter, duration, interpolation)
     * ); this.room.getPlayer().setHand(this.room.getInputBelt().poll().get());
     * break; default: break;
     *
     * }
     */

}
