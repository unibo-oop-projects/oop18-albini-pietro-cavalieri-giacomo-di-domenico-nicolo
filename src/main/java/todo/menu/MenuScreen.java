package todo.menu;

import java.util.Set;
import java.util.function.Consumer;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.utils.Align;

import todo.level.Level;

public class MenuScreen implements Screen {
    private static final String MENU_BACKGROUND_FILE = "assets/rooms/memory-area-fill.png";
    private static final String SETTINGS_LOGO_FILE = "assets/menu/settings-logo.png";
    private static final String UP_ARROW_FILE = "assets/menu/up-arrow.png";
    private static final String LEVEL_BUTTON_FILE = "assets/menu/level-button.png";
    private static final String EXIT_BUTTON_FILE = "assets/menu/left-arrow.png";
    private static final String GAME_TITLE = "//TODO";
    private static final String SETTINGS_TITLE = "Settings";
    private static final String EXIT_TITLE = "Exit";
    private static final String JOYSTIX_FONT_FILE = "assets/fonts/joystix.ttf";
    private static final String ARIAL_BOLD_FONT_FILE = "assets/fonts/arialbd.ttf";
    private static final int NINEPATCH_MEASURE = 16;

    private final Stage stage;
    private final Texture arrowTexture;
    private final Texture backgroundTexture;
    private final Texture levelButtonTexture;
    private final Texture settingsTexture;
    private final Texture exitTexture;

    public MenuScreen(final Game game, final Set<Level> levels) {
        this.stage = new Stage();
        this.arrowTexture = new Texture(Gdx.files.internal(UP_ARROW_FILE));
        this.backgroundTexture = new Texture(Gdx.files.internal(MENU_BACKGROUND_FILE));
        this.levelButtonTexture = new Texture(Gdx.files.internal(LEVEL_BUTTON_FILE));
        this.settingsTexture = new Texture(Gdx.files.internal(SETTINGS_LOGO_FILE));
        this.exitTexture = new Texture(Gdx.files.internal(EXIT_BUTTON_FILE));

        final MenuObserver observer = new MenuObserverImpl();
        Gdx.input.setInputProcessor(this.stage);

        final Table mainTable = new Table();
        final Skin skin = new Skin();
        skin.add("menu-background", this.backgroundTexture);
        mainTable.setBackground(skin.getDrawable("menu-background"));
        mainTable.defaults().pad(10F);
        mainTable.setFillParent(true);

        final Label label = new Label(GAME_TITLE, labelStyleFromFont(JOYSTIX_FONT_FILE, Color.BLACK, 48));
        label.setAlignment(Align.center);

        final Table levelsTable = new Table();
        final ScrollPane scrollPane = new ScrollPane(levelsTable);

        final Texture arrowTexture = new Texture(Gdx.files.internal(UP_ARROW_FILE));
        levels.stream()
              .sorted((x, y) -> Integer.compare(y.getProgressiveNumber(), x.getProgressiveNumber()))
              .forEach(lev -> {
                  final TextButton btn = fromLevelToButton(lev);
                  btn.addListener(new ChangeListener() {

                      @Override
                      public void changed(final ChangeEvent event, final Actor actor) {
                          observer.openLevelScreen(game, lev);
                      }
                  });
                  levelsTable.add(btn).padRight(10);
                  levelsTable.add(new Label(lev.getTitle(), labelStyleFromFont(JOYSTIX_FONT_FILE, Color.BLACK, 20)));
                  levelsTable.row();
                  if (lev.getProgressiveNumber() != 1) {
                      levelsTable.add(new Image(arrowTexture)).left().padLeft(5);
                      levelsTable.row();
                  }
              });

        final Table bottomTable = new Table();
        bottomTable.add(new Label(SETTINGS_TITLE, labelStyleFromFont(JOYSTIX_FONT_FILE, Color.BLACK, 10))).padRight(10);
        bottomTable.add(new Label(EXIT_TITLE, labelStyleFromFont(JOYSTIX_FONT_FILE, Color.BLACK, 10)));
        bottomTable.row();
        bottomTable.add(generateImageButton(this.settingsTexture, t -> observer.openSettingsScreen(t), game));
        bottomTable.add(generateImageButton(this.exitTexture, t -> observer.close(), game));

        mainTable.add(label).fillX();
        mainTable.row();
        mainTable.add(scrollPane).right().grow();
        mainTable.row();
        mainTable.add(bottomTable).bottom().left().expandX().height(60);

        this.stage.addActor(mainTable);
        this.stage.setDebugAll(true);
    }

    @Override
    public void render(final float delta) {
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);
        this.stage.act(delta);
        this.stage.draw();
    }

    private LabelStyle labelStyleFromFont(final String font, final Color color, final int size) {
        final LabelStyle style = new LabelStyle();
        style.font = generateFont(font, color, size);
        return style;
    }

    private BitmapFont generateFont(final String fontName, final Color color, final int size) {
        final FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal(fontName));
        final FreeTypeFontParameter parameter = new FreeTypeFontParameter();
        parameter.color = color;
        parameter.size = size;
        final BitmapFont font = generator.generateFont(parameter);
        generator.dispose();
        return font;
    }

    private TextButton fromLevelToButton(final Level level) {
        final NinePatch levelPatch = new NinePatch(this.levelButtonTexture, NINEPATCH_MEASURE, NINEPATCH_MEASURE,
                NINEPATCH_MEASURE, NINEPATCH_MEASURE);
        final NinePatchDrawable levelDrawable = new NinePatchDrawable(levelPatch);
        final TextButtonStyle numbersStyle = new TextButtonStyle(levelDrawable, levelDrawable, levelDrawable,
                generateFont(ARIAL_BOLD_FONT_FILE, Color.BLACK, 16));
        return new TextButton(Integer.toString(level.getProgressiveNumber()), numbersStyle);
    }

    private ImageButton generateImageButton(final Texture texture, final Consumer<Game> onClick, final Game game) {
        final NinePatch patch = new NinePatch(texture, NINEPATCH_MEASURE, NINEPATCH_MEASURE, NINEPATCH_MEASURE,
                NINEPATCH_MEASURE);
        final NinePatchDrawable drawable = new NinePatchDrawable(patch);
        final ImageButton btn = new ImageButton(drawable);
        btn.addListener(new ChangeListener() {

            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                onClick.accept(game);
            }
        });
        return btn;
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
        this.arrowTexture.dispose();
        this.backgroundTexture.dispose();
        this.levelButtonTexture.dispose();
        this.settingsTexture.dispose();
    }

    @Override
    public void show() {
        // TODO Auto-generated method stub

    }

}
