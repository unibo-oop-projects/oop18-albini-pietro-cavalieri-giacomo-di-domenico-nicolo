package todo.menu;

import java.io.IOException;
import java.util.Objects;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics.DisplayMode;

import todo.controller.ControllerImpl;
import todo.drawables.screens.ResolutionManagerImpl;
import todo.level.Level;
import todo.rooms.RoomControllerImpl;
import todo.screens.LevelScreen;

public class MenuObserverImpl implements MenuObserver {
    private final MenuScreen menu;
    private final SettingsScreen settings;
    private final Game game;

    public MenuObserverImpl(final Game game) {
        Objects.requireNonNull(game);
        this.game = game;
        this.settings = new SettingsScreen(this);
        try {
            this.menu = new MenuScreen(this, new ControllerImpl().getAvailableLevels());
        } catch (final IOException e) {
            throw new IllegalStateException("There was an error uploading the levels");
        }
    }

    @Override
    public void openLevelScreen(final Level level) {
        this.game.setScreen(new LevelScreen(new RoomControllerImpl()));
    }

    @Override
    public void openSettingsScreen() {
        this.game.setScreen(this.settings);
        Gdx.input.setInputProcessor(this.settings.getStage());
    }

    @Override
    public void openMenuScreen() {
        this.game.setScreen(this.menu);
        Gdx.input.setInputProcessor(this.menu.getStage());
    }

    @Override
    public void changeDisplayMode(final DisplayMode mode) {
        ResolutionManagerImpl.getInstance().update().setDisplayMode(mode).apply();
    }

    @Override
    public void changeWindowOrFullscreen(final boolean setFullscreen) {
        ResolutionManagerImpl.getInstance().update().setFullscreen(setFullscreen).apply();
    }

    @Override
    public void close() {
        Gdx.app.exit();
    }
}
