package todo.rooms.tasks;

import todo.controller.ExecutionController;
import todo.rooms.RoomController;
import todo.rooms.RoomEventListener;

public class StepTask extends AbstractRoomTask {
    private boolean hasStepped;

    public StepTask(final RoomController roomController, final ExecutionController execution,
            final RoomEventListener roomEventListener) {
        super(roomController, execution, roomEventListener);
        this.hasStepped = false;
    }

    @Override
    public boolean isDone() {
        if (!this.execution.isVmAtInstructionBoundary()) {
            this.hasStepped = false;
        }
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
