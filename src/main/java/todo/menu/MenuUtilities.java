package todo.menu;

import java.util.function.Consumer;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

import todo.level.Level;

final class MenuUtilities {
    private static final String MENU_BACKGROUND_FILE = "assets/rooms/memory-area-fill.png";
    private static final String SETTINGS_LOGO_FILE = "assets/menu/settings-logo.png";
    private static final String UP_ARROW_FILE = "assets/menu/up-arrow.png";
    private static final String LEVEL_BUTTON_FILE = "assets/menu/level-button.png";
    private static final String EXIT_BUTTON_FILE = "assets/menu/left-arrow.png";
    private static final String SELECT_BOX_BACKGROUND_FILE = "assets/menu/selectbox-background.png";
    private static final String CHECKMARK_FILE = "assets/menu/checkmark.png";

    static final String GAME_TITLE = "//TODO";
    static final String SETTINGS_TITLE = "Settings";
    static final String EXIT_TITLE = "Exit";
    static final String BACK_TITLE = "Back";

    static final String JOYSTIX_FONT_FILE = "assets/fonts/joystix.ttf";
    static final String ARIAL_BOLD_FONT_FILE = "assets/fonts/arialbd.ttf";

    static final int NINEPATCH_MEASURE = 16;
    static final int SCROLL_PATCH_SIZE = 3;

    static final Texture ARROW_TEXTURE = new Texture(Gdx.files.internal(UP_ARROW_FILE));
    static final Texture BACKGROUND_TEXTURE = new Texture(Gdx.files.internal(MENU_BACKGROUND_FILE));
    static final Texture LEVEL_BUTTON_TEXTURE = new Texture(Gdx.files.internal(LEVEL_BUTTON_FILE));
    static final Texture SETTINGS_TEXTURE = new Texture(Gdx.files.internal(SETTINGS_LOGO_FILE));
    static final Texture EXIT_TEXTURE = new Texture(Gdx.files.internal(EXIT_BUTTON_FILE));
    static final Texture SELECT_BOX_BACKGROUND_TEXTURE = new Texture(Gdx.files.internal(SELECT_BOX_BACKGROUND_FILE));
    static final Texture CHECKMARK_TEXTURE = new Texture(Gdx.files.internal(CHECKMARK_FILE));

    private static final Texture SCROLLBAR_TEXTURE = new Texture(Gdx.files.internal("assets/buttons/scroll.png"));
    private static final Texture SCROLLBAR_KNOB_TEXTURE = new Texture(Gdx.files.internal("assets/buttons/knob.png"));
    private static final Texture TRANSPARENT_BUTTON_TEXTURE = new Texture(
            Gdx.files.internal("assets/buttons/transparent.png"));
    private static final Texture SELECTED_BUTTON_TEXTURE = new Texture(
            Gdx.files.internal("assets/buttons/selected.png"));

    static final NinePatch GREEN_BUTTON_PATCH = new NinePatch(BACKGROUND_TEXTURE, NINEPATCH_MEASURE, NINEPATCH_MEASURE,
            NINEPATCH_MEASURE, NINEPATCH_MEASURE);
    static final NinePatch TRANSPARENT_PATCH = new NinePatch(TRANSPARENT_BUTTON_TEXTURE, NINEPATCH_MEASURE,
            NINEPATCH_MEASURE, NINEPATCH_MEASURE, NINEPATCH_MEASURE);
    static final NinePatch SELECTED_PATCH = new NinePatch(SELECTED_BUTTON_TEXTURE, NINEPATCH_MEASURE, NINEPATCH_MEASURE,
            NINEPATCH_MEASURE, NINEPATCH_MEASURE);
    static final NinePatch SCROLLBAR_PATCH = new NinePatch(SCROLLBAR_TEXTURE, SCROLL_PATCH_SIZE, SCROLL_PATCH_SIZE,
            SCROLL_PATCH_SIZE, SCROLL_PATCH_SIZE);
    static final NinePatch SCROLLBAR_KNOB_PATCH = new NinePatch(SCROLLBAR_KNOB_TEXTURE, SCROLL_PATCH_SIZE,
            SCROLL_PATCH_SIZE, SCROLL_PATCH_SIZE, SCROLL_PATCH_SIZE);

    private MenuUtilities() {
    }

    static LabelStyle labelStyleFromFont(final String font, final Color color, final int size) {
        final LabelStyle style = new LabelStyle();
        style.font = generateFont(font, color, size);
        return style;
    }

    static BitmapFont generateFont(final String fontName, final Color color, final int size) {
        final FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal(fontName));
        final FreeTypeFontParameter parameter = new FreeTypeFontParameter();
        parameter.color = color;
        parameter.size = size;
        final BitmapFont font = generator.generateFont(parameter);
        generator.dispose();
        return font;
    }

    static TextButton fromLevelToButton(final Level level) {
        final NinePatch levelPatch = new NinePatch(MenuUtilities.LEVEL_BUTTON_TEXTURE, MenuUtilities.NINEPATCH_MEASURE,
                MenuUtilities.NINEPATCH_MEASURE, MenuUtilities.NINEPATCH_MEASURE, MenuUtilities.NINEPATCH_MEASURE);
        final NinePatchDrawable levelDrawable = new NinePatchDrawable(levelPatch);
        final TextButtonStyle numbersStyle = new TextButtonStyle(levelDrawable, levelDrawable, levelDrawable,
                generateFont(MenuUtilities.ARIAL_BOLD_FONT_FILE, Color.BLACK, 16));
        return new TextButton(Integer.toString(level.getProgressiveNumber()), numbersStyle);
    }

    static ImageButton generateImageButton(final Texture texture, final Consumer<Game> onClick, final Game game) {
        final NinePatch patch = new NinePatch(texture, MenuUtilities.NINEPATCH_MEASURE, MenuUtilities.NINEPATCH_MEASURE,
                MenuUtilities.NINEPATCH_MEASURE, MenuUtilities.NINEPATCH_MEASURE);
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
}
