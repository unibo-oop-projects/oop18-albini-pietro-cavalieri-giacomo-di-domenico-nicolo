package todo.rooms.tasks;

import todo.controller.ExecutionController;
import todo.rooms.Room;

public class VmTask extends AbstractRoomTask {
    public VmTask(final Room room, final ExecutionController execution) {
        super(room, execution);
    }

    @Override
    public boolean isDone() {
        return this.execution.hasFinished() && areAllPendingTasksDone();
    }

    @Override
    public boolean canGo() {
        return areAllPendingTasksDone();
    }
}
