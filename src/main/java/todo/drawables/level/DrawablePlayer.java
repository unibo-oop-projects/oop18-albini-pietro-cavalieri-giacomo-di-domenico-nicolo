package todo.drawables.level;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import todo.drawables.BaseDrawable;
import todo.entities.level.Player;

/**
 * This class represents a drawable player.
 */
public final class DrawablePlayer extends BaseDrawable<Player> {
    private final Texture playerTexture;
    private final Texture playerShadowTexture;

    /**
     * Create a drawable player.
     *
     * @param player is the player entity associated with the drawable
     */
    public DrawablePlayer(final Player player) {
        super(player);
        this.playerTexture = new Texture(Gdx.files.internal("assets/player-placeholder.png"));
        this.playerShadowTexture = new Texture(Gdx.files.internal("assets/player-shadow-placeholder.png"));
    }

    @Override
    public float getUnscaledWidth() {
        return this.playerTexture.getWidth();
    }

    @Override
    public float getUnscaledHeight() {
        return this.playerTexture.getHeight();
    }

    @Override
    public int getZIndex() {
        return 100;
    }

    @Override
    public void onDraw(final SpriteBatch batch, final float deltaTime) {
        batch.draw(this.playerShadowTexture, getEntity().getPosition().x,
                getEntity().getPosition().y - getEntity().getHeight());
        batch.draw(this.playerTexture, getEntity().getPosition().x, getEntity().getPosition().y);
    }

    @Override
    public void onDestroy() {
        this.playerTexture.dispose();
        this.playerShadowTexture.dispose();
    }
}
