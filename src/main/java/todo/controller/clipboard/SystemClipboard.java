package todo.controller.clipboard;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.Objects;
import java.util.Optional;

/**
 * This class is a {@link ClipboardProvider} that allows to interact with the
 * system clipboard allowing to copy and paste strings to/from the current
 * application.
 */
public class SystemClipboard implements ClipboardProvider {
    private static final SystemClipboard SINGLETON = new SystemClipboard();

    private final Clipboard clipboard;

    private SystemClipboard() {
        this.clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
    }

    public static SystemClipboard getInstance() {
        return SINGLETON;
    }

    @Override
    public Optional<String> get() {
        try {
            final String clipboardContent = (String) this.clipboard.getData(DataFlavor.stringFlavor);
            return Optional.of(clipboardContent);
        } catch (final UnsupportedFlavorException | IOException e) {
            // If an error occurs with the clipboard do nothing
        }
        return Optional.empty();
    }

    @Override
    public void set(final String string) {
        final StringSelection content = new StringSelection(Objects.requireNonNull(string));
        try {
            this.clipboard.setContents(content, content);
        } catch (final IllegalStateException e) {
            // This exception only takes place when the clipboard is not available; in this
            // case, rather than throwing an execption, the program simply does nothing.
        }
    }
}
