package todo.rooms.tasks;

import todo.controller.ExecutionController;
import todo.rooms.RoomController;

public class StepTask extends AbstractRoomTask {
    private boolean hasStepped;

    public StepTask(final RoomController roomController, final ExecutionController execution) {
        super(roomController, execution);
        this.hasStepped = false;
    }

    @Override
    public boolean isDone() {
        return this.hasStepped && areAllPendingTasksDone();
    }

    @Override
    protected boolean canGo() {
        return !this.hasStepped;
    }

    @Override
    protected void onAfterTick() {
        this.hasStepped = true;
    }
}
