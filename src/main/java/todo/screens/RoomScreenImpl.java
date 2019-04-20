package todo.screens;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.function.Consumer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;

import todo.drawables.Drawable;
import todo.drawables.DrawableFactory;
import todo.drawables.DrawableFactoryImpl;
import todo.drawables.level.ui.ProgramUI;
import todo.drawables.level.ui.ProgramUIImpl;
import todo.drawables.level.ui.dialogs.DialogResponse;
import todo.drawables.level.ui.dialogs.GameDialogImpl;
import todo.drawables.level.ui.playback.PlaybackControls;
import todo.drawables.level.ui.playback.PlaybackControlsImpl;
import todo.drawables.screens.ResolutionManagerImpl;
import todo.entities.Entity;
import todo.rooms.RoomController;

public final class RoomScreenImpl implements RoomScreen {
    private final RoomController roomController;
    private final List<Entity> entities;
    private final List<Entity> newEntities;
    private final List<Entity> entitiesToRemove;
    private final SortedMap<Integer, List<Drawable<? extends Entity>>> drawables;
    private final Map<Entity, Drawable<? extends Entity>> entitiesToDrawables;
    private final SpriteBatch batch;
    private final ProgramUI programUI;
    private final PlaybackControls playbackControls;
    private final Stage stage;
    private final DrawableFactory drawableFactory;

    public RoomScreenImpl(final RoomController roomController) {
        this.roomController = Objects.requireNonNull(roomController);
        this.entities = new ArrayList<>();
        this.newEntities = new ArrayList<>();
        this.entitiesToRemove = new ArrayList<>();
        this.drawables = new TreeMap<>();
        this.entitiesToDrawables = new HashMap<>();
        // Create the UI
        this.stage = new Stage(ResolutionManagerImpl.getInstance().getCurrentViewport());
        Gdx.input.setInputProcessor(this.stage);
        this.programUI = new ProgramUIImpl(roomController, this.stage);
        this.playbackControls = new PlaybackControlsImpl(roomController, this.stage);
        // Make the sprite batch and the drawables factory
        this.batch = new SpriteBatch();
        this.drawableFactory = new DrawableFactoryImpl();
        // Make the room
        reloadRoom();
        showLevelDescription();
    }

    @Override
    public void show() {
    }

    @Override
    public void render(final float delta) {
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);
        this.roomController.onUpdate(delta);
        updateEntitiesList();
        this.entities.forEach(e -> e.update(delta));
        this.batch.begin();
        this.drawables.forEach((z, dl) -> dl.forEach(d -> d.onDraw(this.batch, delta)));
        this.batch.end();
        this.stage.act(delta);
        this.stage.draw();
    }

    private void updateEntitiesList() {
        this.newEntities.forEach(e -> {
            this.entities.add(e);
            final Drawable<? extends Entity> drawable = this.drawableFactory.fromEntity(e);
            this.entitiesToDrawables.put(e, drawable);
            this.drawables.putIfAbsent(drawable.getZIndex(), new ArrayList<>());
            this.drawables.get(drawable.getZIndex()).add(drawable);
        });
        this.entitiesToRemove.forEach(e -> {
            this.entities.remove(e);
            final Drawable<? extends Entity> drawable = this.entitiesToDrawables.remove(e);
            if (drawable != null) {
                this.drawables.get(drawable.getZIndex()).remove(drawable);
            }
        });
        this.newEntities.clear();
        this.entitiesToRemove.clear();
    }

    @Override
    public void resize(final int width, final int height) {
        this.stage.setViewport(ResolutionManagerImpl.getInstance().getCurrentViewport());
        this.stage.getViewport().update(width, height, true);
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        this.drawables.forEach((z, dl) -> dl.forEach(d -> d.onDestroy()));
        this.programUI.dispose();
        this.playbackControls.dispose();
    }

    @Override
    public ProgramUI getProgramUI() {
        return this.programUI;
    }

    @Override
    public PlaybackControls getPlaybackControls() {
        return this.playbackControls;
    }

    @Override
    public Drawable<? extends Entity> getDrawableOf(final Entity entity) {
        return this.entitiesToDrawables.get(entity);
    }

    @Override
    public void reloadRoom() {
        // Clear everything
        this.entities.clear();
        this.entitiesToDrawables.clear();
        this.drawables.clear();
        // Add the new entities for the new room
        addEntities(this.roomController.getRoom().getFloor(), this.roomController.getRoom().getInputBelt(),
                this.roomController.getRoom().getOutputBelt(), this.roomController.getRoom().getPlayer());
        this.roomController.getRoom().getMemoryArea().ifPresent(ma -> addEntities(ma));
        this.roomController.getRoom().getMemoryArea().ifPresent(ma -> ma.getValueBoxes().forEach(b -> addEntities(b)));
        this.roomController.getRoom().getInputBelt().getValueBoxes().forEach(b -> addEntities(b));
    }

    @Override
    public void addEntities(final Entity... entities) {
        this.newEntities.addAll(Arrays.asList(entities));
    }

    @Override
    public void removeEntity(final Entity entity) {
        this.entitiesToRemove.add(entity);
    }

    @Override
    public void showDialog(final String text, final Consumer<DialogResponse> onButtonPress,
            final GameDialogImpl.ButtonColor color, final DialogResponse... allowedResponses) {
        new GameDialogImpl(this.stage, text, onButtonPress, color, allowedResponses).show();
    }

    @Override
    public void showLevelDescription() {
        new GameDialogImpl(this.stage, this.roomController.getLevelController().getLevelDescription(), p -> {
            // Do nothing on button press.
        }, GameDialogImpl.ButtonColor.GREEN, DialogResponse.OK).show();
    }
}
