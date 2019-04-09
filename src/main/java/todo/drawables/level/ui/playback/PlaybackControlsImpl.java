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
        this.skin.add("copy", new Texture(Gdx.files.internal("assets/buttons/copy.png")));
        this.skin.add("paste", new Texture(Gdx.files.internal("assets/buttons/paste.png")));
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
        final NinePatchDrawable brownButtonDrawable = new NinePatchDrawable(UIConstants.BROWN_BUTTON_PATCH);
        final Drawable undoDrawable = this.skin.getDrawable("undo");
        final Drawable redoDrawable = this.skin.getDrawable("redo");
        final ImageButtonStyle undoStyle = utilityButtonStyle(undoDrawable);
        final ImageButtonStyle redoStyle = utilityButtonStyle(redoDrawable);
        // Make the copy/paste button styles
        final Drawable copyDrawable = this.skin.getDrawable("copy");
        final Drawable pasteDrawable = this.skin.getDrawable("paste");
        final ImageButtonStyle copyStyle = utilityButtonStyle(copyDrawable);
        final ImageButtonStyle pasteStyle = utilityButtonStyle(pasteDrawable);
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
        // Make the copy/paste buttons
        final ImageButton copyButton = new ImageButton(copyStyle);
        copyButton.pad(8f);
        copyButton.addListener(new ChangeListener() {
            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                roomController.onCopy();
            }
        });
        final ImageButton pasteButton = new ImageButton(pasteStyle);
        pasteButton.pad(8f);
        pasteButton.addListener(new ChangeListener() {
            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                roomController.onPaste();
            }
        });
        table.add(copyButton).expand().top().right().width(64f).height(64f);
        table.add(pasteButton).top().right().width(64f).height(64f);
        table.add(undoButton).top().right().width(64f).height(64f);
        table.add(redoButton).top().right().width(64f).height(64f);
        table.add(playStopButton).top().right();
        if (LauncherOptions.getInstance().isDebugModeEnabled()) {
            table.setDebug(true, true);
        }
        Objects.requireNonNull(stage).addActor(table);
    }

    @Override
    public void dispose() {
        this.skin.dispose();
    }

    private ImageButtonStyle utilityButtonStyle(final Drawable image) {
        final NinePatchDrawable brownButtonDrawable = new NinePatchDrawable(UIConstants.BROWN_BUTTON_PATCH);
        return new ImageButtonStyle(brownButtonDrawable, brownButtonDrawable.tint(Color.LIGHT_GRAY),
                brownButtonDrawable, image, image, image);
    }
}
