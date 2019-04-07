package todo.drawables.level.ui;

import java.util.List;

interface LowLevelProgramInstructionActorContainer extends ProgramInstructionActorContainer {
    void addActor(ProgramInstructionActor actor, int position);

    void addActorsGroup(List<ProgramInstructionActor> actors, int firstElementPosition);

    void moveActor(ProgramInstructionActor actor, int newPosition);
}
