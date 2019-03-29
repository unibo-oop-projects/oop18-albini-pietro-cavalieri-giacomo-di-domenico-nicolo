package todo.drawables.level;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.math.Vector2;

import todo.drawables.BaseDrawable;
import todo.drawables.screens.ResolutionManagerImpl;
import todo.entities.level.ValueBox;

/**
 * This clas represents a drawable value box.
 */
public final class DrawableValueBox extends BaseDrawable<ValueBox> {
    private static final float BOX_SIZE = ResolutionManagerImpl.getInstance()
                                                               .getCurrentAspectRatio()
                                                               .getManifest()
                                                               .getScaledValueBoxSize();

    private final Texture numberTexture;
    private final Texture letterTexture;
    private final BitmapFont boxFont;

    public DrawableValueBox(final ValueBox valueBox) {
        super(valueBox);
        this.numberTexture = new Texture(Gdx.files.internal("assets/number-box.png"));
        this.letterTexture = new Texture(Gdx.files.internal("assets/letter-box.png"));
        // Generate the font
        final FreeTypeFontGenerator fontGenerator = new FreeTypeFontGenerator(
                Gdx.files.internal("assets/fonts/arial.ttf"));
        final FreeTypeFontParameter fontParams = new FreeTypeFontParameter();
        fontParams.size = 32;
        this.boxFont = fontGenerator.generateFont(fontParams);
        fontGenerator.dispose();
    }

    @Override
    public float getUnscaledWidth() {
        return BOX_SIZE;
    }

    @Override
    public float getUnscaledHeight() {
        return BOX_SIZE;
    }

    @Override
    public int getZIndex() {
        return 50;
    }

    @Override
    public void onDraw(final SpriteBatch batch, final float deltaTime) {
        final Vector2 pos = getEntity().getPosition();
        super.draw(batch, getCorrectTexture());
        final GlyphLayout layout = new GlyphLayout(this.boxFont, valueAsString());
        this.boxFont.draw(batch, layout, pos.x + getWidth() / 2 - layout.width / 2,
                pos.y + getHeight() / 2 + layout.height / 2);
    }

    @Override
    public void onDestroy() {
        this.numberTexture.dispose();
        this.letterTexture.dispose();
        this.boxFont.dispose();
    }

    private Texture getCorrectTexture() {
        return getEntity().getValue().isASCII() ? this.letterTexture : this.numberTexture;
    }

    private String valueAsString() {
        return getEntity().getValue().isASCII() ? Character.toString((char) getEntity().getValue().asNumber())
                : Integer.toString(getEntity().getValue().asNumber());
    }
}
