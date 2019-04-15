package todo.rooms.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.Vector2;

import todo.controller.ExecutionController;
import todo.drawables.screens.ResolutionManagerImpl;
import todo.entities.level.InputBelt;
import todo.entities.level.MemoryArea;
import todo.entities.level.OutputBelt;
import todo.entities.level.Player;
import todo.entities.level.ValueBox;
import todo.entities.level.ValueBoxImpl;
import todo.entities.tasks.LoopableTask;
import todo.entities.tasks.LoopableTaskManager;
import todo.entities.tasks.common.RunAfterTask;
import todo.entities.tasks.common.Vector2InterpolateTask;
import todo.rooms.Room;
import todo.rooms.RoomController;
import todo.vm.Action;

public abstract class AbstractRoomTask implements LoopableTask {
    private static final float HEIGHT_MOVEMENT_DURATION = 0.25f;
    protected final List<LoopableTaskManager> executingTasks;
    protected final ExecutionController execution;
    private final RoomController roomController;
    private final Room room;
    private final float valueBoxSize;

    public AbstractRoomTask(final RoomController roomController, final ExecutionController execution) {
        this.executingTasks = new ArrayList<>();
        this.execution = Objects.requireNonNull(execution);
        this.roomController = Objects.requireNonNull(roomController);
        this.room = this.roomController.getRoom();
        this.valueBoxSize = ResolutionManagerImpl.getInstance()
                                                 .getCurrentAspectRatio()
                                                 .getManifest()
                                                 .getScaledValueBoxSize();
    }

    @Override
    public void onInit() {
    }

    @Override
    public void onTick(final float deltaTime) {
        if (canGo() && !this.execution.hasFinished()) {
            final Action action = this.execution.step();
            // Utility variables for shorter, more readable code
            final Player player = this.room.getPlayer();
            final Optional<Vector2> handRelativePosition = player.getHand().map(h -> h.getRelativePosition());
            final InputBelt inputBelt = this.room.getInputBelt();
            final OutputBelt outputBelt = this.room.getOutputBelt();
            final Optional<MemoryArea> memoryArea = this.room.getMemoryArea();
            System.out.println(action.getKind());
            switch (action.getKind()) {
                case DROP_MAIN_HAND:
                    player.getHand().ifPresent(hand -> this.roomController.getRoomScreen().removeEntity(hand));
                    player.discardHand();
                    break;
                case PICK_INPUT:
                    this.executingTasks.add(player.getLoopableTaskManager());
                    // this.executingTasks.add(inputBelt.getLoopableTaskManager());
                    player.setHeight(this.valueBoxSize, HEIGHT_MOVEMENT_DURATION);
                    player.getLoopableTaskManager()
                          .add(new RunAfterTask(new Vector2InterpolateTask(player.getPosition(),
                                  inputBelt.getEndPosition(), pos -> player.setPosition(pos), /* CALCOLO VELOCITA */ 1,
                                  Interpolation.linear), () -> {
                                      final ValueBox value = inputBelt.poll().get();
                                      player.setHand(value);
                                  }));
                    break;
                case DROP_OUTPUT:
                    this.executingTasks.add(player.getLoopableTaskManager());
                    // this.executingTasks.add(outputBelt.getLoopableTaskManager());
                    player.setHeight(this.valueBoxSize, HEIGHT_MOVEMENT_DURATION);
                    player.getLoopableTaskManager()
                          .add(new RunAfterTask(
                                  new Vector2InterpolateTask(player.getPosition(), outputBelt.getEndPosition(), pos -> {
                                      player.getHand().get().setRelativePosition(handRelativePosition.get());
                                      player.setPosition(pos);
                                  }, /* CALCOLO VELOCITA */ 1, Interpolation.linear), () -> {
                                      outputBelt.enqueue(player.getHand().get());
                                      player.discardHand();
                                  }));
                    break;
                case LOCATE_MEMORY_ADDRESS: {
                    this.executingTasks.add(player.getLoopableTaskManager());
                    player.getLoopableTaskManager()
                          .add(new RunAfterTask(new Vector2InterpolateTask(player.getPosition(),
                                  memoryArea.get().getCellPosition(action.getMemoryAddress()), pos -> {
                                      player.getHand()
                                            .ifPresent(h -> h.setRelativePosition(handRelativePosition.get()));
                                      player.setPosition(pos);
                                  }, /* CALCOLO VELOCITA */ 1, Interpolation.linear),
                                  () -> player.setHeight(this.valueBoxSize, HEIGHT_MOVEMENT_DURATION)));
                    break;
                }
                case COPY_FROM:
                    this.executingTasks.add(player.getLoopableTaskManager());
                    // Make the new value box
                    final ValueBox originalMemoryCell = memoryArea.get().getValueBox(action.getMemoryAddress()).get();
                    final ValueBox memoryCopy = new ValueBoxImpl.Builder().position(originalMemoryCell.getPosition())
                                                                          .rotation(originalMemoryCell.getRotation())
                                                                          .scale(originalMemoryCell.getScale())
                                                                          .value(originalMemoryCell.getValue())
                                                                          .build();
                    this.roomController.getRoomScreen().addEntities(memoryCopy);
                    player.setHand(memoryCopy);
                    break;
                case COPY_TO:
                    this.executingTasks.add(player.getLoopableTaskManager());
                    player.getLoopableTaskManager()
                          .add(new Vector2InterpolateTask(player.getPosition(),
                                  this.room.getMemoryArea().get().getCellPosition(action.getMemoryAddress()), pos -> {
                                      player.setPosition(pos);
                                      player.getHand()
                                            .get()
                                            .setRelativePosition(player.getHand().get().getRelativePosition());
                                  }, /* CALCOLO VELOCITA */ 1, Interpolation.linear));
                    break;
                default:
                    break;
            }
            onAfterTick();
        }
    }

    @Override
    public void onDestroy() {
    }

    @Override
    public abstract boolean isDone();

    protected abstract boolean canGo();

    protected abstract void onAfterTick();

    protected boolean areAllPendingTasksDone() {
        if (this.executingTasks.stream().allMatch(task -> task.getTasksCount() == 0)) {
            this.executingTasks.clear();
            return true;
        }
        return false;
    }
}
