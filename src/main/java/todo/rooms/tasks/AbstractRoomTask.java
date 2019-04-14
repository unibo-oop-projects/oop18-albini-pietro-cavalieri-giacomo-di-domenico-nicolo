package todo.rooms.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.badlogic.gdx.math.Interpolation;

import todo.controller.ExecutionController;
import todo.entities.level.ValueBox;
import todo.entities.tasks.LoopableTask;
import todo.entities.tasks.LoopableTaskManager;
import todo.entities.tasks.common.Vector2InterpolateTask;
import todo.rooms.Room;
import todo.vm.Action;

public abstract class AbstractRoomTask implements LoopableTask {
    protected final List<LoopableTaskManager> executingTasks;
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
        if (canGo() && !this.execution.hasFinished()) {
            final Action action = this.execution.step();
            System.out.println(action.getKind());
            switch (action.getKind()) {
                case DROP_MAIN_HAND:
                    this.room.getPlayer().discardHand();
                    break;
                case PICK_INPUT:
                    this.executingTasks.add(this.room.getPlayer().getLoopableTaskManager());
                    this.executingTasks.add(this.room.getInputBelt().getLoopableTaskManager());
                    this.room.getPlayer()
                             .getLoopableTaskManager()
                             .add(new Vector2InterpolateTask(this.room.getPlayer().getPosition(),
                                     this.room.getInputBelt().getEndPosition(),
                                     pos -> this.room.getPlayer().setPosition(pos), /* CALCOLO VELOCITA */ 1,
                                     Interpolation.linear));
                    final ValueBox value = this.room.getInputBelt().poll().get();
                    this.room.getPlayer().setHand(value);
                    break;
                case DROP_OUTPUT:
                    this.executingTasks.add(this.room.getPlayer().getLoopableTaskManager());
                    this.executingTasks.add(this.room.getOutputBelt().getLoopableTaskManager());
                    this.room.getPlayer()
                             .getLoopableTaskManager()
                             .add(new Vector2InterpolateTask(this.room.getPlayer().getPosition(),
                                     this.room.getOutputBelt().getEndPosition(), pos -> {
                                         this.room.getPlayer().setPosition(pos);
                                         // this.room.getPlayer()
                                         // .getHand()
                                         // .get()
                                         // .setRelativePosition(
                                         // this.room.getPlayer().getHand().get().getRelativePosition());
                                     }, /* CALCOLO VELOCITA */ 1, Interpolation.linear));
                    this.room.getOutputBelt().enqueue(this.room.getPlayer().getHand().get());
                    this.room.getPlayer().discardHand();
                    break;
                case COPY_FROM:
                    this.executingTasks.add(this.room.getPlayer().getLoopableTaskManager());
                    this.room.getPlayer()
                             .getLoopableTaskManager()
                             .add(new Vector2InterpolateTask(this.room.getPlayer().getPosition(),
                                     this.room.getMemoryArea().get().getCellPosition(action.getMemoryAddress()),
                                     pos -> this.room.getPlayer().setPosition(pos), /* CALCOLO VELOCITA */ 1,
                                     Interpolation.linear));
                    break;
                case COPY_TO:
                    this.executingTasks.add(this.room.getPlayer().getLoopableTaskManager());
                    this.room.getPlayer()
                             .getLoopableTaskManager()
                             .add(new Vector2InterpolateTask(this.room.getPlayer().getPosition(),
                                     this.room.getMemoryArea().get().getCellPosition(action.getMemoryAddress()),
                                     pos -> {
                                         this.room.getPlayer().setPosition(pos);
                                         this.room.getPlayer()
                                                  .getHand()
                                                  .get()
                                                  .setRelativePosition(
                                                          this.room.getPlayer().getHand().get().getRelativePosition());
                                     }, /* CALCOLO VELOCITA */ 1, Interpolation.linear));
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
        if (this.executingTasks.stream().allMatch(task -> task.getTasksCount() == 0)) {
            this.executingTasks.clear();
            return true;
        }
        return false;
    }
}
