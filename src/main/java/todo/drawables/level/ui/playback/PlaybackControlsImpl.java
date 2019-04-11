package todo.drawables.level.ui.playback;

import java.util.Objects;
import java.util.function.BiConsumer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton.ImageButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener.ChangeEvent;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

import todo.launcher.LauncherOptions;
import todo.rooms.RoomController;
import todo.utils.UIConstants;

public class PlaybackControlsImpl implements PlaybackControls {
    private static final float SMALL_BUTTON_PAD = 8f;
    private static final float SMALL_BUTTON_SIZE = 64f;

    private final Skin skin;
    private final RoomController roomController;
    private final ImageButtonStyle playStyle;
    private final ImageButtonStyle stopStyle;
    private final ImageButton undoButton;
    private final ImageButton redoButton;
    private final ImageButton playStopButton;
    private final ImageButton stepButton;

    public PlaybackControlsImpl(final RoomController roomController, final Stage stage) {
        this.roomController = Objects.requireNonNull(roomController);
        final Table table = new Table();
        table.setBounds(0, 0, Gdx.graphics.getWidth() * 0.67f, Gdx.graphics.getHeight());
        // Create the skin
        this.skin = new Skin();
        this.skin.add("play", new Texture(Gdx.files.internal("assets/buttons/play.png")));
        this.skin.add("stop", new Texture(Gdx.files.internal("assets/buttons/stop.png")));
        this.skin.add("step", new Texture(Gdx.files.internal("assets/buttons/step.png")));
        this.skin.add("undo", new Texture(Gdx.files.internal("assets/buttons/undo.png")));
        this.skin.add("redo", new Texture(Gdx.files.internal("assets/buttons/redo.png")));
        this.skin.add("copy", new Texture(Gdx.files.internal("assets/buttons/copy.png")));
        this.skin.add("paste", new Texture(Gdx.files.internal("assets/buttons/paste.png")));
        // Make the step button style
        final Drawable stepDrawable = this.skin.getDrawable("step");
        final ImageButtonStyle stepStyle = makeButtonStyle(stepDrawable, UIConstants.BROWN_BUTTON_PATCH);
        // Make the play/stop button styles
        final Drawable playDrawable = this.skin.getDrawable("play");
        final Drawable stopDrawable = this.skin.getDrawable("stop");
        this.playStyle = makeHoldableButtonStyle(playDrawable, UIConstants.GREEN_BUTTON_PATCH);
        this.stopStyle = makeHoldableButtonStyle(stopDrawable, UIConstants.RED_BUTTON_PATCH);
        // Make the undo/redo button styles
        final Drawable undoDrawable = this.skin.getDrawable("undo");
        final Drawable redoDrawable = this.skin.getDrawable("redo");
        final ImageButtonStyle undoStyle = makeButtonStyle(undoDrawable, UIConstants.BROWN_BUTTON_PATCH);
        final ImageButtonStyle redoStyle = makeButtonStyle(redoDrawable, UIConstants.BROWN_BUTTON_PATCH);
        // Make the copy/paste button styles
        final Drawable copyDrawable = this.skin.getDrawable("copy");
        final Drawable pasteDrawable = this.skin.getDrawable("paste");
        final ImageButtonStyle copyStyle = makeButtonStyle(copyDrawable, UIConstants.BROWN_BUTTON_PATCH);
        final ImageButtonStyle pasteStyle = makeButtonStyle(pasteDrawable, UIConstants.BROWN_BUTTON_PATCH);
        // Make the step button
        this.stepButton = makeButton(stepStyle, (e, a) -> roomController.onStep());
        // Make the play/stop button
        this.playStopButton = makeButton(this.playStyle, (e, a) -> {
            if (roomController.isPlaying()) {
                roomController.onStop();
            } else {
                roomController.onPlay();
            }
        });
        // Make the undo/redo buttons
        this.undoButton = makeButton(undoStyle, SMALL_BUTTON_PAD, (e, a) -> roomController.onUndo());
        this.redoButton = makeButton(redoStyle, SMALL_BUTTON_PAD, (e, a) -> roomController.onRedo());
        // Make the copy/paste buttons
        final ImageButton copyButton = makeButton(copyStyle, SMALL_BUTTON_PAD, (e, a) -> roomController.onCopy());
        final ImageButton pasteButton = makeButton(pasteStyle, SMALL_BUTTON_PAD, (e, a) -> roomController.onPaste());
        table.add(copyButton).expand().top().right().width(SMALL_BUTTON_SIZE).height(SMALL_BUTTON_SIZE);
        table.add(pasteButton).top().right().width(SMALL_BUTTON_SIZE).height(SMALL_BUTTON_SIZE);
        table.add(this.undoButton).top().right().width(SMALL_BUTTON_SIZE).height(SMALL_BUTTON_SIZE);
        table.add(this.redoButton).top().right().width(SMALL_BUTTON_SIZE).height(SMALL_BUTTON_SIZE);
        table.add(this.playStopButton).top().right();
        table.add(this.stepButton).top().right();
        if (LauncherOptions.getInstance().isDebugModeEnabled()) {
            table.setDebug(true, true);
        }
        stage.addActor(table);
    }

    @Override
    public void refresh() {
        // Disable the undo button if there's nothing to undo
        if (this.roomController.canUndo()) {
            this.undoButton.setTouchable(Touchable.enabled);
            this.undoButton.setColor(Color.WHITE);
        } else {
            this.undoButton.setTouchable(Touchable.disabled);
            this.undoButton.setColor(Color.RED);
        }
        // Disable the redo button if there's nothing to redo
        if (this.roomController.canRedo()) {
            this.redoButton.setTouchable(Touchable.enabled);
            this.redoButton.setColor(Color.WHITE);
        } else {
            this.redoButton.setTouchable(Touchable.disabled);
            this.redoButton.setColor(Color.RED);
        }
        // Switch between play and stop buttons
        if (this.roomController.isPlaying()) {
            this.playStopButton.setStyle(this.stopStyle);
            this.playStopButton.setChecked(false);
        } else {
            this.playStopButton.setStyle(this.playStyle);
            this.playStopButton.setChecked(false);
        }
        // Disable the step button if necessary
        if (this.roomController.canStep()) {
            this.stepButton.setColor(Color.WHITE);
            this.stepButton.setTouchable(Touchable.enabled);
        } else {
            this.stepButton.setColor(Color.RED);
            this.stepButton.setTouchable(Touchable.disabled);
        }
    }

    @Override
    public void dispose() {
        this.skin.dispose();
    }

    private ImageButtonStyle makeHoldableButtonStyle(final Drawable image, final NinePatch ninePatch) {
        final NinePatchDrawable buttonDrawable = new NinePatchDrawable(ninePatch);
        final NinePatchDrawable heldButtonDrawable = buttonDrawable.tint(Color.LIGHT_GRAY);
        return new ImageButtonStyle(buttonDrawable, heldButtonDrawable, heldButtonDrawable, image, image, image);
    }

    private ImageButtonStyle makeButtonStyle(final Drawable image, final NinePatch ninePatch) {
        final NinePatchDrawable buttonDrawable = new NinePatchDrawable(ninePatch);
        return new ImageButtonStyle(buttonDrawable, buttonDrawable.tint(Color.LIGHT_GRAY), buttonDrawable, image, image,
                image);
    }

    private ImageButton makeButton(final ImageButtonStyle style, final BiConsumer<ChangeEvent, Actor> onClick) {
        final ImageButton button = new ImageButton(style);
        button.addListener(new ChangeListener() {
            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                onClick.accept(event, actor);
            }
        });
        return button;
    }

    private ImageButton makeButton(final ImageButtonStyle style, final float pad,
            final BiConsumer<ChangeEvent, Actor> onClick) {
        final ImageButton button = makeButton(style, onClick);
        button.pad(pad);
        return button;
    }
}
