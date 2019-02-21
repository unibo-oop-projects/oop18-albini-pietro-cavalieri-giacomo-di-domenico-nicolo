package todo.level;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

import todo.level.LevelImpl.LevelBuilder;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

/**
 * Simple implementation of the LevelsList interface.
 */
public class LevelsListImpl implements LevelsManager {

    private final List<Level> levels;

    /**
     * TODO When LevelsListImpl is created it has to load all the levels from the
     * XML files. Still working on it. Right now it creates a default list to run
     * some tests and see if the class works, forgive me the magic numbers. The
     * constructor is also going to check that no two levels have the same
     * progressive numbers.
     */
    public LevelsListImpl() {
        this.levels = new ArrayList<>();
        this.levels.add(
                new LevelBuilder("Post Office", 0, 2).setAllowedInstructions(Arrays.asList(new Input(), new Output()))
                        .setSolution(Arrays.asList(new Input())).build());
        this.levels.add(new LevelBuilder("Copy Floor", 1, 3).setAllowedInstructions(Arrays.asList(new Input()))
                .setSolution(Arrays.asList(new Input())).build());
    }

    @Override
    public List<Level> getAllLevels() {
        return Collections.unmodifiableList(this.levels);
    }

    @Override
    public Level getLevel(final String levelTitle) {
        return this.levels.stream().filter(lev -> lev.getTitle().equals(levelTitle)).findFirst()
                .orElseThrow(NoSuchElementException::new);
    }

    @Override
    public String getTitle(final int index) {
        return this.levels.get(index).getTitle();
    }

}
