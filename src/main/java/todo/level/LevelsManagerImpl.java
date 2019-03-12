package todo.level;

import java.util.Collections;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;

import todo.level.inputs.RandomNaturalsGenerator;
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
        this.levels.add(new LevelImpl.LevelBuilder().setTitle("Post Office").setMemoryAddressesCount(0)
                .setInputGenerator(new RandomNaturalsGenerator()).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).build());
        this.levels.add(new LevelImpl.LevelBuilder().setTitle("Busy Post Office").setMemoryAddressesCount(3)
                .setInputGenerator(new RandomNaturalsGenerator()).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).build());
    }

    @Override
    public Set<Level> getAllLevels() {
        return Collections.unmodifiableSet(this.levels);
    }

    @Override
    public Level getLevel(final String title) {
        return this.levels.stream().filter(lev -> lev.getTitle().equals(title)).findFirst()
                .orElseThrow(NoSuchElementException::new);
    }
}
