package todo.menu;

import java.util.Set;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;

import todo.launcher.LauncherOptions;
import todo.level.Level;

public class MenuScreen implements StageScreen {
    private final Stage stage;

    public MenuScreen(final Game game, final MenuObserver observer, final Set<Level> levels) {
        this.stage = new Stage();
        Gdx.input.setInputProcessor(this.stage);

        final Table mainTable = new Table();
        final Skin skin = new Skin();
        skin.add("menu-background", MenuUtilities.BACKGROUND_TEXTURE);
        mainTable.setBackground(skin.getDrawable("menu-background"));
        mainTable.defaults().pad(10F);
        mainTable.setFillParent(true);

        final Label label = new Label(MenuUtilities.GAME_TITLE,
                MenuUtilities.labelStyleFromFont(MenuUtilities.JOYSTIX_FONT_FILE, Color.BLACK, 48));
        label.setAlignment(Align.center);

        final Table levelsTable = new Table();
        final ScrollPane scrollPane = new ScrollPane(levelsTable);

        levels.stream()
              .sorted((x, y) -> Integer.compare(y.getProgressiveNumber(), x.getProgressiveNumber()))
              .forEach(lev -> {
                  final TextButton btn = MenuUtilities.fromLevelToButton(lev);
                  btn.addListener(new ChangeListener() {

                      @Override
                      public void changed(final ChangeEvent event, final Actor actor) {
                          observer.openLevelScreen(game, lev);
                      }
                  });
                  levelsTable.add(btn).padRight(10);
                  levelsTable.add(new Label(lev.getTitle(),
                          MenuUtilities.labelStyleFromFont(MenuUtilities.JOYSTIX_FONT_FILE, Color.BLACK, 20)));
                  levelsTable.row();
                  if (lev.getProgressiveNumber() != 1) {
                      levelsTable.add(new Image(MenuUtilities.ARROW_TEXTURE)).left().padLeft(5);
                      levelsTable.row();
                  }
              });

        final Table bottomTable = new Table();
        bottomTable.add(new Label(MenuUtilities.SETTINGS_TITLE,
                MenuUtilities.labelStyleFromFont(MenuUtilities.JOYSTIX_FONT_FILE, Color.BLACK, 10))).padRight(10);
        bottomTable.add(new Label(MenuUtilities.EXIT_TITLE,
                MenuUtilities.labelStyleFromFont(MenuUtilities.JOYSTIX_FONT_FILE, Color.BLACK, 10)));
        bottomTable.row();
        bottomTable.add(MenuUtilities.generateImageButton(MenuUtilities.SETTINGS_TEXTURE,
                t -> observer.openSettingsScreen(), game)).padRight(10);
        bottomTable.add(MenuUtilities.generateImageButton(MenuUtilities.EXIT_TEXTURE, t -> observer.close(), game));

        mainTable.add(label).fillX();
        mainTable.row();
        mainTable.add(scrollPane).grow();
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
    }

    @Override
    public void show() {
    }

    @Override
    public Stage getStage() {
        return this.stage;
    }

}
