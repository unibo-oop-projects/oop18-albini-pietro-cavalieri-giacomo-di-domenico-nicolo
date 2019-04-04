package todo.screens;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import todo.drawables.Drawable;
import todo.drawables.DrawableFactory;
import todo.drawables.DrawableFactoryImpl;
import todo.drawables.level.ui.ProgramUI;
import todo.drawables.level.ui.ProgramUIImpl;
import todo.entities.Entity;
import todo.entities.level.ValueBox;
import todo.entities.level.ValueBoxImpl;
import todo.rooms.Room;
import todo.rooms.RoomController;
import todo.rooms.RoomImpl;
import todo.vm.Value;

public class LevelScreen implements Screen {

    private final List<Entity> entities;
    private final SortedMap<Integer, List<Drawable<? extends Entity>>> drawables;
    private final SpriteBatch batch;
    private final Room room;
    private final ProgramUI programUI;
    private final RoomController roomController;

    public LevelScreen(final RoomController roomController) {
        this.roomController = roomController;
        this.entities = new ArrayList<>();
        this.drawables = new TreeMap<>();
        this.programUI = new ProgramUIImpl(roomController);
        this.batch = new SpriteBatch();
        final DrawableFactory drawableFactory = new DrawableFactoryImpl();
        final ValueBox box = new ValueBoxImpl.Builder().value(Value.ascii('A')).build();
        final ValueBox box2 = new ValueBoxImpl.Builder().value(Value.ascii('B')).build();
        this.room = new RoomImpl.Builder().initialInput(box, box2).memoryArea(3, 3).build();
        this.entities.addAll(Arrays.asList(this.room.getFloor(), this.room.getInputBelt(), this.room.getOutputBelt(),
                this.room.getPlayer()));
        this.room.getMemoryArea().ifPresent(ma -> this.entities.add(ma));
        this.entities.add(box);
        this.entities.add(box2);

        for (final Entity e : this.entities) {
            final Drawable<? extends Entity> drawable = drawableFactory.fromEntity(e);
            this.drawables.putIfAbsent(drawable.getZIndex(), new ArrayList<>());
            this.drawables.get(drawable.getZIndex()).add(drawable);
        }
    }

    @Override
    public void show() {
        // TODO Auto-generated method stub

    }

    @Override
    public void render(final float delta) {
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);
        this.entities.forEach(e -> e.update(delta));
        this.batch.begin();
        this.drawables.forEach((z, dl) -> dl.forEach(d -> d.onDraw(this.batch, delta)));
        this.batch.end();
        this.programUI.getStage().act(delta);
        this.programUI.getStage().draw();
    }

    @Override
    public void resize(final int width, final int height) {
        // TODO Auto-generated method stub

    }

    @Override
    public void pause() {
        // TODO Auto-generated method stub

    }

    @Override
    public void resume() {
        // TODO Auto-generated method stub

    }

    @Override
    public void hide() {
        // TODO Auto-generated method stub

    }

    @Override
    public void dispose() {
        this.drawables.forEach((z, dl) -> dl.forEach(d -> d.onDestroy()));
    }
}
