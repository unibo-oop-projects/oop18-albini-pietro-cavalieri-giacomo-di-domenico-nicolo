package todo.rooms.tasks;

import todo.controller.ExecutionController;
import todo.rooms.RoomController;
import todo.rooms.RoomEventListener;

public class VmTask extends AbstractRoomTask {
    public VmTask(final RoomController roomController, final ExecutionController execution,
            final RoomEventListener roomEventLister) {
        super(roomController, execution, roomEventLister);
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
