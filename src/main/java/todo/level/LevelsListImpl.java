package todo.level;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import todo.level.LevelImpl.LevelBuilder;
import todo.vm.MicrocodeBuilder;
import todo.vm.instructions.Instruction;

/**
 * Simple implementation of the LevelsList interface.
 */
public class LevelsListImpl implements AllLevels {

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
        final Instruction instr = new Instruction() {

            @Override
            public void buildMicrocode(final MicrocodeBuilder builder) {
            }
        };
        this.levels.add(new LevelBuilder("Post Office", 1, 2).addAllowedInstructions(Arrays.asList(instr))
                .addSolution(Arrays.asList(instr)).build());
        this.levels.add(new LevelBuilder("Copy Floor", 2, 3).addAllowedInstructions(Arrays.asList(instr))
                .addSolution(Arrays.asList(instr)).build());
    }

    @Override
    public List<Level> getAllLevels() {
        return Collections.unmodifiableList(this.levels);
    }

    @Override
    public Level getLevel(final String levelTitle) {
        return this.levels.stream().filter(lev -> lev.getTitle().equals(levelTitle)).findFirst()
                .orElseThrow(IllegalArgumentException::new);
    }

    @Override
    public String getTitle(final int number) {
        return this.levels.get(number - 1).getTitle();
    }

}
