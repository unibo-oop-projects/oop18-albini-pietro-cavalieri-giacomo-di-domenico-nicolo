package todo.controller;

import java.io.IOException;
import java.util.Collections;
import java.util.Set;

import todo.level.Level;
import todo.level.LevelsStorage;
import todo.level.LevelsStorageImpl;
import todo.utils.Checks;

public class ControllerImpl implements Controller {
    private final static float STARTING_SPEED = (float) 0.5;
    private final static float MINIMUM_SPEED = (float) 0.1;
    private final static float MAXIMUM_SPEED = (float) 1.0;
    private final LevelsStorage levels;
    private float gameSpeed;

    public ControllerImpl() {
        this.gameSpeed = STARTING_SPEED;
        try {
            this.levels = new LevelsStorageImpl();
        } catch (final IOException e) {
            // TODO: handle the exception in a different!
            throw new IllegalArgumentException();
        }
    }

    @Override
    public LevelController loadLevel(final String levelName) {
        return new LevelControllerImpl(this.levels.getLevel(levelName));
    }

    @Override
    public Set<Level> getAvailableLevels() {
        return Collections.unmodifiableSet(this.levels.getAllLevels());
    }

    @Override
    public void setGameSpeed(final float gameSpeed) {
        Checks.require(gameSpeed > MINIMUM_SPEED && gameSpeed <= MAXIMUM_SPEED, IllegalArgumentException.class);
        this.gameSpeed = gameSpeed;
    }

    @Override
    public float getGameSpeed() {
        return this.gameSpeed;
    }

}
