package todo.drawables.level.ui.playback;

import java.util.Objects;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton.ImageButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

import todo.drawables.level.ui.UIConstants;
import todo.launcher.LauncherOptions;
import todo.rooms.RoomController;

public class PlaybackControlsImpl implements PlaybackControls {
    private final Skin skin;
    private boolean isPlaying;

    public PlaybackControlsImpl(final RoomController roomController, final Stage stage) {
        final Table table = new Table();
        table.setBounds(0, 0, Gdx.graphics.getWidth() * 0.67f, Gdx.graphics.getHeight());
        // Create the skin
        this.skin = new Skin();
        this.skin.add("play", new Texture(Gdx.files.internal("assets/buttons/play.png")));
        this.skin.add("stop", new Texture(Gdx.files.internal("assets/buttons/stop.png")));
        this.skin.add("undo", new Texture(Gdx.files.internal("assets/buttons/undo.png")));
        this.skin.add("redo", new Texture(Gdx.files.internal("assets/buttons/redo.png")));
        // Make the play/stop button styles
        final NinePatchDrawable greenButtonDrawable = new NinePatchDrawable(UIConstants.GREEN_BUTTON_PATCH);
        final NinePatchDrawable redButtonDrawable = new NinePatchDrawable(UIConstants.RED_BUTTON_PATCH);
        final NinePatchDrawable clickedGreenButtonDrawable = greenButtonDrawable.tint(Color.LIGHT_GRAY);
        final NinePatchDrawable clickedRedButtonDrawable = redButtonDrawable.tint(Color.LIGHT_GRAY);
        final Drawable playDrawable = this.skin.getDrawable("play");
        final Drawable stopDrawable = this.skin.getDrawable("stop");
        final ImageButtonStyle playStyle = new ImageButtonStyle(greenButtonDrawable, clickedGreenButtonDrawable,
                clickedGreenButtonDrawable, playDrawable, playDrawable, playDrawable);
        final ImageButtonStyle stopStyle = new ImageButtonStyle(redButtonDrawable, clickedRedButtonDrawable,
                clickedRedButtonDrawable, stopDrawable, stopDrawable, stopDrawable);
        // Make the undo/redo button styles
        final NinePatchDrawable undoRedoDrawable = new NinePatchDrawable(UIConstants.BROWN_BUTTON_PATCH);
        final Drawable undoDrawable = this.skin.getDrawable("undo");
        final Drawable redoDrawable = this.skin.getDrawable("redo");
        final ImageButtonStyle undoStyle = new ImageButtonStyle(undoRedoDrawable,
                undoRedoDrawable.tint(Color.LIGHT_GRAY), undoRedoDrawable, undoDrawable, undoDrawable, undoDrawable);
        final ImageButtonStyle redoStyle = new ImageButtonStyle(undoRedoDrawable,
                undoRedoDrawable.tint(Color.LIGHT_GRAY), undoRedoDrawable, redoDrawable, redoDrawable, redoDrawable);
        // Make the play/stop button
        this.isPlaying = false;
        final ImageButton playStopButton = new ImageButton(playStyle);
        playStopButton.addListener(new ChangeListener() {
            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                if (PlaybackControlsImpl.this.isPlaying) {
                    roomController.onStop();
                    playStopButton.setStyle(playStyle);
                } else {
                    roomController.onPlay();
                    playStopButton.setStyle(stopStyle);
                }
                PlaybackControlsImpl.this.isPlaying = !PlaybackControlsImpl.this.isPlaying;
            }
        });
        // Make the undo/redo buttons
        final ImageButton undoButton = new ImageButton(undoStyle);
        undoButton.pad(8f);
        undoButton.addListener(new ChangeListener() {
            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                roomController.onUndo();
            }
        });
        final ImageButton redoButton = new ImageButton(redoStyle);
        redoButton.pad(8f);
        redoButton.addListener(new ChangeListener() {
            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                roomController.onRedo();
            }
        });
        table.add(undoButton).expand().bottom().right().width(64f).height(64f);
        table.add(redoButton).bottom().right().width(64f).height(64f);
        table.add(playStopButton).bottom().right();
        if (LauncherOptions.getInstance().isDebugModeEnabled()) {
            table.setDebug(true, true);
        }
        Objects.requireNonNull(stage).addActor(table);
    }

    @Override
    public void dispose() {
        this.skin.dispose();
    }
}
