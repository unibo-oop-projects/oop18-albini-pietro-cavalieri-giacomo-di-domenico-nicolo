package todo.rooms.tasks;

import todo.controller.ExecutionController;
import todo.controller.RoomController;
import todo.rooms.RoomEventListener;
import todo.screens.RoomScreen;

public class VmTask extends AbstractRoomTask {
    public VmTask(final RoomController roomController, final RoomScreen roomScreen, final ExecutionController execution,
            final RoomEventListener roomEventLister) {
        super(roomController, roomScreen, execution, roomEventLister);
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
