package todo.level;

import java.util.Collections;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;

import todo.level.inputs.RandomNaturalsGenerator;
import todo.utils.UniqueId;
import todo.vm.instructions.Input;

/**
 * See {@link LevelsManager}.
 */
public class LevelsManagerImpl implements LevelsManager {

    private final Set<Level> levels;

    /**
     * TODO When LevelsListImpl is created it has to load all the levels from the
     * XML files. Still working on it. Right now it creates a default set to run
     * some tests and see if the class works, forgive me the magic numbers. The
     * constructor is also going to check that no two levels have the same id.
     */
    public LevelsManagerImpl() {
        this.levels = new HashSet<>();
        this.levels.add(new LevelBuilderImpl("Mail Room", 2, new RandomNaturalsGenerator(10))
                .addAllowedInstruction(Input.class).addToSolution(new Input()).build());
        this.levels.add(new LevelBuilderImpl("Busy Mail Room", 3, new RandomNaturalsGenerator(10))
                .addAllowedInstruction(Input.class).addToSolution(new Input()).build());
    }

    @Override
    public Set<Level> getAllLevels() {
        return Collections.unmodifiableSet(this.levels);
    }

    @Override
    public Level getLevel(final UniqueId uniqueId) {
        return this.levels.stream().filter(lev -> lev.getId().equals(uniqueId)).findFirst()
                .orElseThrow(NoSuchElementException::new);
    }
}
