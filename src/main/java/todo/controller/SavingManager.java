package todo.controller;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import todo.controller.program.Program;
import todo.level.Level;
import todo.vm.instructions.Instruction;
import todo.vm.parser.ParserImpl;
import todo.vm.printer.PrintableInstruction;
import todo.vm.printer.Printer;
import todo.vm.printer.PrinterImpl;

public class SavingManager {
    private final static String SAVE_DIRECTORY = System.getProperty("user.home") + System.getProperty("file.separator")
            + ".todo";

    static {
        new File(SAVE_DIRECTORY).mkdirs();
    }

    private SavingManager() {
    }

    public static void saveProgram(final Program programToSave, final String levelName) {
        final Printer printer = new PrinterImpl();
        programToSave.getInstructions().stream().map(instr -> (PrintableInstruction) instr).forEach(printer::add);

        try (final BufferedWriter writer = new BufferedWriter(
                new FileWriter(SAVE_DIRECTORY + System.getProperty("file.separator") + levelName))) {
            writer.write(printer.generate());
        } catch (final IOException e) {
            // TODO: handle
        }
    }

    public static Optional<List<Instruction>> loadProgram(final Level level) {
        final List<String> lines = new ArrayList<>();
        try {
            lines.addAll(Files.readAllLines(
                    new File(SAVE_DIRECTORY + System.getProperty("file.separator") + level.getTitle()).toPath()));
        } catch (final IOException e) {
            return Optional.empty();
        }
        return Optional.of(new ParserImpl().parse(lines.stream().collect(Collectors.joining("\n"))));
    }
}
