package todo.drawables.level;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

import todo.drawables.BaseDrawable;
import todo.drawables.screens.ResolutionManagerImpl;
import todo.entities.level.Floor;

/**
 * This class represents a drawable floor.
 */
public final class DrawableFloor extends BaseDrawable<Floor> {

    private final TextureRegion floorTexture;
    private final TextureRegion wallsTexture;

    /**
     * Create a drawable floor
     * 
     * @param entity is the floor entity associated with this drawable
     */
    public DrawableFloor(final Floor entity) {
        super(entity);
        this.floorTexture = ResolutionManagerImpl.getInstance().getScaledRoomAspectRatio().getFloorTexture();
        this.wallsTexture = ResolutionManagerImpl.getInstance().getScaledRoomAspectRatio().getWallsTexture();
    }

    @Override
    public float getUnscaledWidth() {
        return this.floorTexture.getRegionWidth() * ResolutionManagerImpl.getInstance().getScaleFactor();
    }

    @Override
    public float getUnscaledHeight() {
        return this.floorTexture.getRegionHeight() * ResolutionManagerImpl.getInstance().getScaleFactor();
    }

    @Override
    public int getZIndex() {
        return 0;
    }

    @Override
    public void onDraw(final SpriteBatch batch, final float deltaTime) {
        final Vector2 pos = getEntity().getPosition();
        final float wallsWidth = this.wallsTexture.getRegionWidth()
                * ResolutionManagerImpl.getInstance().getScaleFactor();
        final float wallsHeight = this.wallsTexture.getRegionHeight()
                * ResolutionManagerImpl.getInstance().getScaleFactor();
        // First draw the floor, then the surrounding walls
        batch.draw(this.floorTexture, pos.x, pos.y, getWidth(), getHeight());
        batch.draw(this.wallsTexture, 0f, 0f, wallsWidth, wallsHeight);
    }
}
