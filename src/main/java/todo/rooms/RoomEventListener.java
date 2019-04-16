package todo.rooms;

import todo.controller.OptimizationGoal;
import todo.events.EventManager;
import todo.events.ExecutionErrorEvent;
import todo.events.PathologicalInputEvent;
import todo.events.SuccessfulExecutionEvent;
import todo.events.WrongOutputEvent;

class RoomEventListener {
    private final static String RED = "#CC0404";
    private final static String GREEN = "#157115";
    private final RoomController roomController;

    public RoomEventListener(final RoomController roomController) {
        this.roomController = roomController;
    }

    public void listen(final EventManager manager) {
        manager.listen(WrongOutputEvent.class, this::handleWrongOutput);
        manager.listen(ExecutionErrorEvent.class, this::handleExecutionError);
        manager.listen(SuccessfulExecutionEvent.class, this::handleSuccessfulExecution);
        manager.listen(PathologicalInputEvent.class, this::handlePathologicalInput);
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

    private String formatOptimizationGoal(final OptimizationGoal goal) {
        return (goal.isReached() ? "[" + GREEN + "]completed!" : "[" + RED + "]failed") + "[] (" + goal.getResult()
                + "/" + goal.getTarget() + ")";
    }
}
