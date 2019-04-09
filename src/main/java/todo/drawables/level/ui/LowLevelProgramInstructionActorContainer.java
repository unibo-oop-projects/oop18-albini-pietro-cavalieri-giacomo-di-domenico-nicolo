package todo.drawables.level.ui;

import java.util.List;
import java.util.Map;

/**
 * This internal use only interface is an extension of the
 * {@link ProgramInstructionActorContainer} to allow more fine-grained
 * operations that don't involve modifying the program. This interface is used
 * by the {@link ProgramUI} to avoid infinite loops, where during the refresh
 * phase the program isn't changed by the actors being added or moved.
 */
interface LowLevelProgramInstructionActorContainer extends ProgramInstructionActorContainer {
    /**
     * Add an actor to the specified position without modifying the underlying
     * program.
     *
     * @param actor is the actor to be added
     * @param position is the position of the actor
     */
    void addActor(ProgramInstructionActor actor, int position);

    /**
     * Add a group of actors to the specified position without modifying the
     * underlying program.
     *
     * @param actors is a list of actors that belong to the same group to be added
     * @param firstElementPosition is the position of the first actor in the group
     */
    void addActorsGroup(List<ProgramInstructionActor> actors, int firstElementPosition);

    /**
     * Move all the actors so that their positions are the ones specified by the
     * corresponding values in the map.
     *
     * @param positions is the map of new positions for each actor
     */
    void moveToMatchPositions(Map<ProgramInstructionActor, Integer> positions);
}
