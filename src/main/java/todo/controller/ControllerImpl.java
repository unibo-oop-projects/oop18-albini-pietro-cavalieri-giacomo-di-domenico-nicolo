package todo.controller;

import java.io.IOException;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

import todo.controller.clipboard.ClipboardProvider;
import todo.model.level.Level;
import todo.model.level.LevelsStorage;
import todo.model.level.LevelsStorageImpl;
import todo.utils.Checks;

public class ControllerImpl implements Controller {
    private final static float MINIMUM_SPEED = 0.1f;
    private final static float MAXIMUM_SPEED = 1.0f;
    private final ClipboardProvider clipboard;
    private final LevelsStorage levels;
    private float gameSpeed;

    public ControllerImpl(final ClipboardProvider clipboard) throws IOException {
        this.clipboard = Objects.requireNonNull(clipboard);
        this.levels = new LevelsStorageImpl();
        this.gameSpeed = MINIMUM_SPEED;
    }

    @Override
    public LevelController loadLevel(final String levelName) {
        return new LevelControllerImpl(this.levels.getLevel(levelName), this.clipboard);
    }

    @Override
    public Set<Level> getAvailableLevels() {
        return Collections.unmodifiableSet(this.levels.getAllLevels());
    }

    @Override
    public void setGameSpeed(final float gameSpeed) {
        Checks.require(gameSpeed >= MINIMUM_SPEED && gameSpeed <= MAXIMUM_SPEED, IllegalArgumentException.class);
        this.gameSpeed = gameSpeed;
    }

    @Override
    public float getGameSpeed() {
        return this.gameSpeed;
    }

}
