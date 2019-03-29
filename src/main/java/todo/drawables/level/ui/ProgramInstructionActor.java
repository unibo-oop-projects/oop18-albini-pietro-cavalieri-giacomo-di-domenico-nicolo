package todo.drawables.level.ui;

import java.util.Optional;

public interface ProgramInstructionActor extends InstructionActor {
    Optional<Integer> getMemoryAddress();
}
