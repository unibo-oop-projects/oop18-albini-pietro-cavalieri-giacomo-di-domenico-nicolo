package todo.controller.clipboard;

import java.util.Optional;

public interface ClipboardProvider {
    /**
     * @return the string content of the clipboard, if any
     */
    Optional<String> get();

    /**
     * @param string the string to be copied on the clipboard overwriting any
     *            previously present one
     */
    void set(String string);
}
