package todo.rooms.tasks;

import todo.controller.ExecutionController;
import todo.rooms.RoomController;

public class VmTask extends AbstractRoomTask {
    public VmTask(final RoomController roomController, final ExecutionController execution) {
        super(roomController, execution);
    }

    @Override
    public boolean isDone() {
        return this.execution.hasFinished() && areAllPendingTasksDone();
    }

    @Override
    protected boolean canGo() {
        return areAllPendingTasksDone();
    }

    @Override
    protected void onAfterTick() {
    }
}
