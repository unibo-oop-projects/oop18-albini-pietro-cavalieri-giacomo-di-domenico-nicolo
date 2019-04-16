package todo.rooms;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import todo.controller.OptimizationGoal;
import todo.events.EventManager;
import todo.events.ExecutionErrorEvent;
import todo.events.PathologicalInputEvent;
import todo.events.SuccessfulExecutionEvent;
import todo.events.WrongOutputEvent;

class RoomEventListenerImpl implements RoomEventListener {
    private final static String RED = "#CC0404";
    private final static String GREEN = "#157115";
    private final RoomController roomController;
    private final List<Runnable> deferred;

    public RoomEventListenerImpl(final RoomController roomController, final EventManager manager) {
        this.roomController = roomController;
        this.deferred = new ArrayList<>();
        manager.listen(WrongOutputEvent.class, deferred(this::handleWrongOutput));
        manager.listen(ExecutionErrorEvent.class, deferred(this::handleExecutionError));
        manager.listen(SuccessfulExecutionEvent.class, deferred(this::handleSuccessfulExecution));
        manager.listen(PathologicalInputEvent.class, deferred(this::handlePathologicalInput));
    }

    @Override
    public void animationsCompleted() {
        this.deferred.forEach(action -> {
            action.run();
        });
        this.deferred.clear();
    }

    private void handleWrongOutput(final WrongOutputEvent event) {
        this.roomController.getRoomScreen().showDialog("The output you provided is not the one expected.", r -> {
            this.roomController.onStop();
        });
    }

    private void handleExecutionError(final ExecutionErrorEvent event) {
        this.roomController.getRoomScreen()
                           .showDialog("An error occured during your program execution:\n" + event.getMessage(), r -> {
                               this.roomController.onStop();
                           });
    }

    private void handlePathologicalInput(final PathologicalInputEvent event) {
        this.roomController.getRoomScreen()
                           .showDialog(
                                   "While your solution works for this input, it fails with other randomly generated ones.\n"
                                           + "The input that caused the failure will be used for the next run.",
                                   r -> {
                                       this.roomController.onStop();
                                   });
    }

    private void handleSuccessfulExecution(final SuccessfulExecutionEvent event) {
        final String instructions = "Instructions challenge: " + formatOptimizationGoal(event.getInstructionsGoal());
        final String steps = "Steps challenge: " + formatOptimizationGoal(event.getStepsGoal());
        this.roomController.getRoomScreen().showDialog("Your program works!\n\n" + instructions + "\n" + steps, r -> {
            this.roomController.onStop();
        });
    }

    private <T> Consumer<T> deferred(final Consumer<T> toDecorate) {
        return arg -> this.deferred.add(() -> toDecorate.accept(arg));
    }

    private String formatOptimizationGoal(final OptimizationGoal goal) {
        return (goal.isReached() ? "[" + GREEN + "]completed!" : "[" + RED + "]failed") + "[] (" + goal.getResult()
                + "/" + goal.getTarget() + ")";
    }
}
