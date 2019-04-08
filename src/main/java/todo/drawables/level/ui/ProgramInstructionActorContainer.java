package todo.drawables.level.ui;

import java.util.List;

import todo.vm.instructions.Instruction;

/**
 * This interface represents a container that can hold
 * {@link ProgramInstructionActor} and their order in the program.
 */
public interface ProgramInstructionActorContainer {
    /**
     * Get the position of an actor in the container.
     *
     * @param actor is the actor to find
     * @return the position of the specified actor, if present
     */
    int getPosition(ProgramInstructionActor actor);

    /**
     * Add the specified actor to the specified position.
     *
     * @param actor is the actor to be added
     * @param position is the position of the actor
     */
    void add(ProgramInstructionActor actor, int position);

    /**
     * Add the specified group of actors to the specified position, counting from
     * the first element of the group.
     *
     * @param actors is the list of actors that are in the same group
     * @param firstElementPosition is the position of the first element of the group
     */
    void addGroup(List<ProgramInstructionActor> actors, int firstElementPosition);

    /**
     * Move the specified actor to the new desided position
     *
     * @param actor is the actor to be moved
     * @param newPosition is the new position of the actor
     */
    void move(ProgramInstructionActor actor, int newPosition);

    /**
     * Delete the specified actor from the container.
     *
     * @param actor is the actor to be deleted
     */
    void delete(ProgramInstructionActor actor);

    /**
     * Reload the instruction held in the specified actor, triggering a UI refresh.
     *
     * @param actor is the actor whose instruction needs to be refreshed
     * @param newInstruction is the new instruction associated to the actor
     */
    void reloadInstruction(ProgramInstructionActor actor, Instruction newInstruction);

    /**
     * Get the group which the specified actor belongs to.
     *
     * @param member is one member of the desided group
     * @return the group that contains the specified member
     */
    List<ProgramInstructionActor> getGroup(ProgramInstructionActor member);

    /**
     * @return all the actors ordered by ascending position
     */
    List<ProgramInstructionActor> getAll();

    /**
     * @return the number of instruction actors in list
     */
    int getSize();

    /**
     * Clear the container.
     */
    void clear();
}
