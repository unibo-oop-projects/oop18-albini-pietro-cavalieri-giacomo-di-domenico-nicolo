package todo.screens;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.VerticalGroup;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Payload;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Source;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Target;

import todo.drawables.Drawable;
import todo.drawables.DrawableFactory;
import todo.drawables.DrawableFactoryImpl;
import todo.drawables.level.ui.DraggableInstructionActor;
import todo.drawables.level.ui.InstructionActor;
import todo.drawables.level.ui.InstructionActorFactory;
import todo.drawables.level.ui.TemplateInstructionActorFactory;
import todo.entities.Entity;
import todo.entities.level.ValueBox;
import todo.entities.level.ValueBoxImpl;
import todo.rooms.Room;
import todo.rooms.RoomImpl;
import todo.vm.Value;

public class LevelScreen implements Screen {

    private final List<Entity> entities;
    private final SortedMap<Integer, List<Drawable<? extends Entity>>> drawables;
    private final SpriteBatch batch;
    private final Room room;
    private final Stage stage;

    public LevelScreen() {
        this.entities = new ArrayList<>();
        this.drawables = new TreeMap<>();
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

        this.stage = new Stage();
        Gdx.input.setInputProcessor(this.stage);

        final Skin skin = new Skin();
        skin.add("ui-bg", new Texture(Gdx.files.internal("assets/ui-bg.png")));
        skin.add("placeholder", new Texture(Gdx.files.internal("assets/wall.png")));

        final DragAndDrop dragAndDrop = new DragAndDrop();

        final Table table = new Table();
        table.setBounds(Gdx.graphics.getWidth() * 0.67f, 0, Gdx.graphics.getWidth() * 0.33f, Gdx.graphics.getHeight());
        table.setBackground(skin.getDrawable("ui-bg"));

        final VerticalGroup commandsGroup = new VerticalGroup();
        commandsGroup.setWidth(table.getWidth() / 2);
        final InstructionActorFactory<InstructionActor> templateFactory = new TemplateInstructionActorFactory(
                table.getWidth() / 2);
        for (final InstructionActor btn : templateFactory.getAll()) {
            commandsGroup.addActor(new DraggableInstructionActor(btn, dragAndDrop).getActor());
        }
        table.add(commandsGroup).width(table.getWidth() / 2).expand();

        final VerticalGroup programGroup = new VerticalGroup();
        final Image img = new Image(skin.getDrawable("placeholder"));
        programGroup.addActor(img);
        final ScrollPane pane = new ScrollPane(programGroup);
        table.add(pane).width(table.getWidth() / 2).expand();

        table.setDebug(true, true);
        this.stage.addActor(table);

        dragAndDrop.addTarget(new Target(img) {

            @Override
            public boolean drag(final Source source, final Payload payload, final float x, final float y,
                    final int pointer) {
                return true;
            }

            @Override
            public void drop(final Source source, final Payload payload, final float x, final float y,
                    final int pointer) {
            }
        });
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
        this.stage.act(delta);
        this.stage.draw();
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
