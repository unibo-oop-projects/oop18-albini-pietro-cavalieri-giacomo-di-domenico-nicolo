package todo.drawables.level.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.NinePatch;

public final class UIConstants {
    private static final Texture GREEN_BUTTON_TEXTURE = new Texture(Gdx.files.internal("assets/buttons/green.png"));
    private static final Texture RED_BUTTON_TEXTURE = new Texture(Gdx.files.internal("assets/buttons/red.png"));
    private static final Texture BROWN_BUTTON_TEXTURE = new Texture(Gdx.files.internal("assets/buttons/brown.png"));
    private static final Texture BLUE_BUTTON_TEXTURE = new Texture(Gdx.files.internal("assets/buttons/blue.png"));
    private static final int BUTTON_PATCH_SIZE = 16;

    public static final NinePatch GREEN_BUTTON_PATCH = new NinePatch(GREEN_BUTTON_TEXTURE, BUTTON_PATCH_SIZE,
            BUTTON_PATCH_SIZE, BUTTON_PATCH_SIZE, BUTTON_PATCH_SIZE);
    public static final NinePatch RED_BUTTON_PATCH = new NinePatch(RED_BUTTON_TEXTURE, BUTTON_PATCH_SIZE,
            BUTTON_PATCH_SIZE, BUTTON_PATCH_SIZE, BUTTON_PATCH_SIZE);
    public static final NinePatch BLUE_BUTTON_PATCH = new NinePatch(BLUE_BUTTON_TEXTURE, BUTTON_PATCH_SIZE,
            BUTTON_PATCH_SIZE, BUTTON_PATCH_SIZE, BUTTON_PATCH_SIZE);
    public static final NinePatch BROWN_BUTTON_PATCH = new NinePatch(BROWN_BUTTON_TEXTURE, BUTTON_PATCH_SIZE,
            BUTTON_PATCH_SIZE, BUTTON_PATCH_SIZE, BUTTON_PATCH_SIZE);

    public static final FileHandle ARIAL_FILE = Gdx.files.internal("assets/fonts/arial.ttf");

    private UIConstants() {
    }
}
