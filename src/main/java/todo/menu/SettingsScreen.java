package todo.menu;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics.DisplayMode;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox.CheckBoxStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.List.ListStyle;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane.ScrollPaneStyle;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox.SelectBoxStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.utils.Align;

import todo.drawables.screens.ResolutionManagerImpl;
import todo.launcher.LauncherOptions;

public class SettingsScreen implements StageScreen {
    private final Stage stage;

    public SettingsScreen(final Game game, final MenuObserver observer) {
        this.stage = new Stage();

        final Table mainTable = new Table();
        Gdx.input.setInputProcessor(this.stage);

        final Skin skin = new Skin();
        skin.add("settings-background", MenuUtilities.BACKGROUND_TEXTURE);
        mainTable.setBackground(skin.getDrawable("settings-background"));
        mainTable.defaults().pad(10);
        mainTable.setFillParent(true);

        final Label title = new Label(MenuUtilities.SETTINGS_TITLE,
                MenuUtilities.labelStyleFromFont(MenuUtilities.JOYSTIX_FONT_FILE, Color.BLACK, 48));
        title.setAlignment(Align.center);

        final Table aspectRatioTable = new Table();

        // Make the two labels
        final LabelStyle windowLabelStyle = MenuUtilities.labelStyleFromFont(MenuUtilities.JOYSTIX_FONT_FILE,
                Color.BLACK, 20);
        final Label windowLabel = new Label("Set window mode", windowLabelStyle);

        final LabelStyle displayLabelStyle = MenuUtilities.labelStyleFromFont(MenuUtilities.JOYSTIX_FONT_FILE,
                Color.BLACK, 20);
        final Label displayLabel = new Label("Choose display mode", displayLabelStyle);

        // Make the select box
        final NinePatchDrawable backgroundDrawable = new NinePatchDrawable(
                new NinePatch(MenuUtilities.SELECT_BOX_BACKGROUND_TEXTURE));
        final NinePatchDrawable scrollbarDrawable = new NinePatchDrawable(MenuUtilities.SCROLLBAR_PATCH);
        final NinePatchDrawable scrollbarKnobDrawable = new NinePatchDrawable(MenuUtilities.SCROLLBAR_KNOB_PATCH);
        final ScrollPaneStyle scrollStyle = new ScrollPaneStyle(backgroundDrawable, scrollbarDrawable,
                scrollbarKnobDrawable, scrollbarDrawable, scrollbarKnobDrawable);
        final ListStyle listStyle = new ListStyle(
                MenuUtilities.generateFont(MenuUtilities.JOYSTIX_FONT_FILE, Color.BLACK, 16), Color.BLUE, Color.BLACK,
                new NinePatchDrawable(MenuUtilities.SELECTED_PATCH));
        final SelectBoxStyle selectBoxStyle = new SelectBoxStyle(
                MenuUtilities.generateFont(MenuUtilities.JOYSTIX_FONT_FILE, Color.BLACK, 16), Color.BLACK,
                backgroundDrawable, scrollStyle, listStyle);

        final SelectBox<DisplayMode> displayModes = new SelectBox<>(selectBoxStyle);
        displayModes.setAlignment(Align.center);
        displayModes.setItems(
                ResolutionManagerImpl.getInstance().getSupportedDisplayModes().toArray(new DisplayMode[0]));
        displayModes.addListener(new ChangeListener() {

            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                observer.changeDisplayMode(displayModes.getSelected());
            }
        });

        // Make the Checkbox
        final NinePatchDrawable checkmarkDrawable = new NinePatchDrawable(
                new NinePatch(MenuUtilities.CHECKMARK_TEXTURE));
        final CheckBoxStyle checkBoxStyle = new CheckBoxStyle(backgroundDrawable, checkmarkDrawable,
                MenuUtilities.generateFont(MenuUtilities.JOYSTIX_FONT_FILE, Color.BLACK, 16), Color.BLACK);
        final CheckBox windowOnOff = new CheckBox("", checkBoxStyle);
        windowOnOff.addListener(new ChangeListener() {

            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                observer.changeWindowOrFullscreen(!windowOnOff.isChecked());
            }

        });

        aspectRatioTable.add(windowLabel).padRight(10);
        aspectRatioTable.add(windowOnOff);
        aspectRatioTable.row().padTop(50);
        aspectRatioTable.add(displayLabel).padRight(10);
        aspectRatioTable.add(displayModes);

        final Table bottomTable = new Table();
        bottomTable.add(new Label(MenuUtilities.BACK_TITLE,
                MenuUtilities.labelStyleFromFont(MenuUtilities.JOYSTIX_FONT_FILE, Color.BLACK, 10)));
        bottomTable.row();
        bottomTable.add(
                MenuUtilities.generateImageButton(MenuUtilities.EXIT_TEXTURE, t -> observer.openMenuScreen(), game));

        mainTable.add(title).fillX();
        mainTable.row();
        mainTable.add(aspectRatioTable).grow();
        mainTable.row();
        mainTable.add(bottomTable).bottom().left().expandX().height(60);

        this.stage.addActor(mainTable);
        this.stage.setDebugAll(LauncherOptions.getInstance().isDebugModeEnabled());
    }

    @Override
    public void render(final float delta) {
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);
        this.stage.act(delta);
        this.stage.draw();

    }

    @Override
    public void resize(final int width, final int height) {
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
    }

    @Override
    public void show() {
    }

    @Override
    public Stage getStage() {
        return this.stage;
    }

}
