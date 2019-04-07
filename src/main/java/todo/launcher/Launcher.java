package todo.launcher;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import todo.launcher.platforms.Platform;
import todo.launcher.platforms.PlatformRegistry;

/**
 * The launcher is a wrapper program that detects the system running the program
 * and starts the game with the correct flags specific for that platform.
 */
public class Launcher {
    private final static String TO_LAUNCH = "todo.App";
    private final static String DEBUG_FILE_NAME = ".todo-debug";

    public static void main(final String[] args) {
        int exitValue;
        try {
            final Process process = buildProcess().start();
            while (true) {
                try {
                    exitValue = process.waitFor();
                    break;
                } catch (final InterruptedException e) {
                    continue;
                }
            }
        } catch (final IOException e) {
            e.printStackTrace();
            exitValue = 1;
        }
        System.exit(exitValue);
    }

    private static ProcessBuilder buildProcess() {
        final Platform platform = PlatformRegistry.getCurrent();
        final List<String> args = new ArrayList<>();
        args.add(platform.getJvmExecutable());
        args.add("-cp");
        args.add(System.getProperty("java.class.path"));
        platform.getCommandLineFlags().forEach(args::add);
        args.add(TO_LAUNCH);
        final ProcessBuilder builder = new ProcessBuilder(args);
        final Map<String, String> env = builder.environment();
        if (!env.containsKey("TODO_DEBUG") && isDebugModeEnabled()) {
            env.put("TODO_DEBUG", "1");
        }
        return builder.inheritIO();
    }

    private static boolean isDebugModeEnabled() {
        return new File(DEBUG_FILE_NAME).exists();
    }
}
