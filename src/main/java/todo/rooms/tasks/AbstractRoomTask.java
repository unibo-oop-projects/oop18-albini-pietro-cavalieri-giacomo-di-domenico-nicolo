package todo.rooms.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.badlogic.gdx.math.Interpolation;

import todo.controller.ExecutionController;
import todo.entities.tasks.LoopableTask;
import todo.entities.tasks.common.Vector2InterpolateTask;
import todo.rooms.Room;
import todo.vm.Action;

public abstract class AbstractRoomTask implements LoopableTask {
    protected final List<LoopableTask> executingTasks;

    protected final ExecutionController execution;
    private final Room room;

    public AbstractRoomTask(final Room room, final ExecutionController execution) {
        this.executingTasks = new ArrayList<>();
        this.execution = Objects.requireNonNull(execution);
        this.room = Objects.requireNonNull(room);
    }

    @Override
    public void onInit() {
    }

    @Override
    public void onTick(final float deltaTime) {
        if (areAllPendingTasksDone()) {
            System.out.println(areAllPendingTasksDone());
        }
        if (canGo() && !this.execution.hasFinished()) {
            final Action action = this.execution.step();
            switch (action.getKind()) {
                case DROP_MAIN_HAND:
                    this.room.getPlayer().discardHand();
                    break;
                case PICK_INPUT:
                    final LoopableTask task = new Vector2InterpolateTask(this.room.getPlayer().getPosition(),
                            this.room.getInputBelt().getEndPosition(), pos -> this.room.getPlayer().setPosition(pos),
                            /* CALCOLO VELOCITA */ 1, Interpolation.linear);
                    this.room.getPlayer().getLoopableTaskManager().add(task);
                    this.executingTasks.add(task);
                    this.room.getPlayer()
                             .setHeight(this.room.getInputBelt().getEndPosition().y, /* CALCOLO VELOCITA */1);
                    this.room.getPlayer().setHand(this.room.getInputBelt().poll().get());
                    System.out.println("PICK");
                    break;
                default:
                    break;
            }
        }
    }

    @Override
    public void onDestroy() {
    }

    @Override
    public abstract boolean isDone();

    public abstract boolean canGo();

    protected boolean areAllPendingTasksDone() {
        if (this.executingTasks.stream().allMatch(task -> task.isDone())) {
            this.executingTasks.clear();
            return true;
        }
        return false;
    }
}
