package todo.drawables.level.ui.dialogs;

/**
 * This interface represents a dialog in the game.
 */
public interface GameDialog {
    /**
     * @return the user's last response when closing the dialog
     */
    DialogResponse getResponse();

    /**
     * Show the dialog.
     */
    void show();
}
