package todo.drawables.level.ui;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import todo.controller.program.Program;
import todo.utils.Checks;
import todo.vm.instructions.Instruction;

/**
 * This class is an implementation of the
 * {@link ProgramInstructionActorContainer} interface.
 */
public class ProgramInstructionActorContainerImpl implements LowLevelProgramInstructionActorContainer {
    private final List<ProgramInstructionActor> actors;
    private final Program program;

    /**
     * Create a new program instruction actor container.
     *
     * @param program is the program of the controller that is passed to the VM
     */
    public ProgramInstructionActorContainerImpl(final Program program) {
        this.actors = new LinkedList<>();
        this.program = Objects.requireNonNull(program);
    }

    @Override
    public int getPosition(final ProgramInstructionActor actor) {
        return this.actors.indexOf(Objects.requireNonNull(actor));
    }

    @Override
    public void add(final ProgramInstructionActor actor, final int position) {
        addActor(actor, position);
        this.program.add(position, Objects.requireNonNull(actor).getInstruction());
    }

    @Override
    public void addActor(final ProgramInstructionActor actor, final int position) {
        this.actors.add(position, Objects.requireNonNull(actor));
    }

    @Override
    public void move(final ProgramInstructionActor actor, final int newPosition) {
        this.program.move(this.program.getInstructionIndex(Objects.requireNonNull(actor).getInstruction()),
                newPosition);
        this.actors.remove(Objects.requireNonNull(actor));
        this.actors.add(newPosition, actor);
    }

    @Override
    public void moveToMatchPositions(final Map<ProgramInstructionActor, Integer> positions) {
        // Make sure every actor is accounted for
        positions.forEach((a, i) -> Checks.require(this.actors.contains(a), IllegalArgumentException.class,
                "At least one actor is missing from the positions map"));
        this.actors.sort((a, b) -> Integer.compare(positions.get(a), positions.get(b)));
    }

    @Override
    public void delete(final ProgramInstructionActor actor) {
        this.program.remove(this.program.getInstructionIndex(Objects.requireNonNull(actor).getInstruction()));
        this.actors.remove(actor);
    }

    @Override
    public void reloadInstruction(final ProgramInstructionActor actor, final Instruction instruction) {
        this.program.replace(this.program.getInstructionIndex(actor.getInstruction()), instruction);
    }

    @Override
    public List<ProgramInstructionActor> getAll() {
        return new ArrayList<>(this.actors);
    }

    @Override
    public int getSize() {
        return this.actors.size();
    }

    @Override
    public void clear() {
        this.actors.clear();
    }
}
