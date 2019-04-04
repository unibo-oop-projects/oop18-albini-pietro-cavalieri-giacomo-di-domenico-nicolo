package todo.drawables.level.ui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/**
 * This class is an implementation of the
 * {@link ProgramInstructionActorContainer} interface.
 */
public class ProgramInstructionActorContainerImpl implements ProgramInstructionActorContainer {
    private final List<ProgramInstructionActor> actors;
    private final Map<ProgramInstructionActor, List<ProgramInstructionActor>> actorsGroups;
    private final BiConsumer<ProgramInstructionActor, Integer> onAdd;
    private final BiConsumer<ProgramInstructionActor, Integer> onMove;
    private final Consumer<ProgramInstructionActor> onDelete;

    /**
     * Create a new program instruction actor container without listeners to the
     * add/move/delete events.
     */
    public ProgramInstructionActorContainerImpl() {
        this((a, i) -> {
        }, (a, i) -> {
        }, a -> {
        });
    }

    /**
     * Create a new program instruction actor container with the specified event
     * handlers.
     *
     * @param onAdd is a consumer that takes the added
     *            {@link ProgramInstructionActor} and its position
     * @param onMove is a consumer that takes the moved
     *            {@link ProgramInstructionActor} and its new position
     * @param onDelete is a consumer that takes the soon-to-be-deleted
     *            {@link ProgramInstructionActor}
     */
    public ProgramInstructionActorContainerImpl(final BiConsumer<ProgramInstructionActor, Integer> onAdd,
            final BiConsumer<ProgramInstructionActor, Integer> onMove,
            final Consumer<ProgramInstructionActor> onDelete) {
        this.actors = new LinkedList<>();
        this.actorsGroups = new HashMap<>();
        this.onAdd = Objects.requireNonNull(onAdd);
        this.onMove = Objects.requireNonNull(onMove);
        this.onDelete = Objects.requireNonNull(onDelete);
    }

    @Override
    public int getPosition(final ProgramInstructionActor actor) {
        return this.actors.indexOf(Objects.requireNonNull(actor));
    }

    @Override
    public void add(final ProgramInstructionActor actor, final int position) {
        this.actors.add(position, Objects.requireNonNull(actor));
        this.actorsGroups.put(actor, Arrays.asList(actor));
        this.onAdd.accept(actor, position);
    }

    @Override
    public void addGroup(final List<ProgramInstructionActor> actors, final int firstElementPosition) {
        for (int i = 0; i < Objects.requireNonNull(actors).size(); i++) {
            this.actors.add(firstElementPosition + i, actors.get(i));
            this.actorsGroups.put(actors.get(i), new LinkedList<>(actors));
            this.onAdd.accept(actors.get(i), firstElementPosition + i);
        }
    }

    @Override
    public void move(final ProgramInstructionActor actor, final int newPosition) {
        this.actors.remove(Objects.requireNonNull(actor));
        this.actors.add(newPosition, actor);
        this.onMove.accept(actor, newPosition);
    }

    @Override
    public void delete(final ProgramInstructionActor actor) {
        final List<ProgramInstructionActor> actorsInGroup = this.actorsGroups.get(Objects.requireNonNull(actor));
        for (final ProgramInstructionActor actorInGroup : actorsInGroup) {
            this.onDelete.accept(actorInGroup);
            this.actorsGroups.remove(actorInGroup);
            this.actors.remove(actorInGroup);
        }
    }

    @Override
    public List<ProgramInstructionActor> getGroup(final ProgramInstructionActor member) {
        return new ArrayList<>(this.actorsGroups.get(Objects.requireNonNull(member)));
    }

    @Override
    public List<ProgramInstructionActor> getAll() {
        return new ArrayList<>(this.actors);
    }

    @Override
    public int getSize() {
        return this.actors.size();
    }
}
