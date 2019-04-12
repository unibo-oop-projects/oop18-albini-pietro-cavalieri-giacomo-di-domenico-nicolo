package todo.screens;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import java.util.TreeMap;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;

import todo.drawables.Drawable;
import todo.drawables.DrawableFactory;
import todo.drawables.DrawableFactoryImpl;
import todo.drawables.level.ui.ProgramUI;
import todo.drawables.level.ui.ProgramUIImpl;
import todo.drawables.level.ui.playback.PlaybackControls;
import todo.drawables.level.ui.playback.PlaybackControlsImpl;
import todo.entities.Entity;
import todo.entities.level.ValueBox;
import todo.entities.level.ValueBoxImpl;
import todo.rooms.Room;
import todo.rooms.RoomController;
import todo.rooms.RoomImpl;
import todo.vm.Value;

public class RoomScreenImpl implements RoomScreen {
    private final List<Entity> entities;
    private final SortedMap<Integer, List<Drawable<? extends Entity>>> drawables;
    private final Map<Entity, Drawable<? extends Entity>> entitiesToDrawables;
    private final SpriteBatch batch;
    private final Room room;
    private final ProgramUI programUI;
    private final PlaybackControls playbackControls;
    private final Stage stage;
    private final DrawableFactory drawableFactory;

    public RoomScreenImpl(final RoomController roomController) {
        Objects.requireNonNull(roomController);
        this.entities = new ArrayList<>();
        this.drawables = new TreeMap<>();
        this.entitiesToDrawables = new HashMap<>();
        // Create the UI
        this.stage = new Stage();
        Gdx.input.setInputProcessor(this.stage);
        this.programUI = new ProgramUIImpl(roomController, this.stage);
        this.playbackControls = new PlaybackControlsImpl(roomController, this.stage);
        this.batch = new SpriteBatch();
        this.drawableFactory = new DrawableFactoryImpl();
        final ValueBox box = new ValueBoxImpl.Builder().value(Value.ascii('A')).build();
        final ValueBox box2 = new ValueBoxImpl.Builder().value(Value.ascii('B')).build();
        this.room = new RoomImpl.Builder().initialInput(box, box2).memoryArea(3, 3).build();
        this.entities.addAll(Arrays.asList(this.room.getFloor(), this.room.getInputBelt(), this.room.getOutputBelt(),
                this.room.getPlayer()));
        this.room.getMemoryArea().ifPresent(ma -> this.entities.add(ma));
        this.entities.add(box);
        this.entities.add(box2);

        for (final Entity e : this.entities) {
            final Drawable<? extends Entity> drawable = this.drawableFactory.fromEntity(e);
            this.drawables.putIfAbsent(drawable.getZIndex(), new ArrayList<>());
            this.drawables.get(drawable.getZIndex()).add(drawable);
            this.entitiesToDrawables.put(e, drawable);
        }
    }

    @Override
    public void show() {
    }

    @Override
    public void render(final float delta) {
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);
        this.entities.forEach(e -> e.update(delta));
        this.batch.begin();
        this.drawables.forEach((z, dl) -> dl.forEach(d -> d.onDraw(this.batch, delta)));
        this.batch.end();
        this.stage.act(delta);
        this.stage.draw();
    }

    @Override
    public void resize(final int width, final int height) {
        this.stage.getViewport().update(width, height);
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
    public void addEntity(final Entity entity) {
        this.entities.add(entity);
        final Drawable<? extends Entity> drawable = this.drawableFactory.fromEntity(entity);
        this.drawables.putIfAbsent(drawable.getZIndex(), new ArrayList<>());
        this.drawables.get(drawable.getZIndex()).add(drawable);
    }

    @Override
    public void removeEntity(final Entity entity) {
        this.entities.remove(entity);
        final Drawable<? extends Entity> drawable = this.entitiesToDrawables.get(entity);
        this.drawables.get(drawable.getZIndex()).remove(drawable);
    }
}
