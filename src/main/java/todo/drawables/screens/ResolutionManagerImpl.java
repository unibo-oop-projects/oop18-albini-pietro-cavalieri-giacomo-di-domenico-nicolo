package todo.drawables.screens;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics.DisplayMode;

public class ResolutionManagerImpl implements ResolutionManager {

    private static final float EPSILON = 0.001f;
    private static ResolutionManager INSTANCE = null;

    public static ResolutionManager getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ResolutionManagerImpl();
        }
        return INSTANCE;
    }

    private AspectRatio currentAspectRatio;
    private DisplayMode currentDisplayMode;
    private RoomAspectRatio scaledAspectRatio;
    private boolean fullscreen;
    private boolean modified;

    private ResolutionManagerImpl() {
        // TODO read config from file?
        this.fullscreen = false;
        this.currentAspectRatio = AspectRatio.SIXTEEN_NINTHS;
        this.currentDisplayMode = Gdx.graphics.getDisplayMode();
        this.scaledAspectRatio = new ScaledRoomAspectRatio(this.currentAspectRatio.getRoomAspectRatio(),
                getScaleFactor());
    }

    @Override
    public List<DisplayMode> getSupportedDisplayModes() {
        // Find every display mode that has a supported aspect ratio
        final List<Float> aspectRatios = Arrays.asList(AspectRatio.values())
                                               .stream()
                                               .map(ar -> (float) ar.getRoomAspectRatio().getAspectRatioWidth()
                                                       / ar.getRoomAspectRatio().getAspectRatioHeight())
                                               .collect(Collectors.toList());
        return Arrays.asList(Gdx.graphics.getDisplayModes())
                     .stream()
                     .filter(dm -> aspectRatios.stream()
                                               .anyMatch(ar -> Math.abs((float) dm.width / dm.height - ar) < EPSILON))
                     .collect(Collectors.toList());
    }

    @Override
    public DisplayMode getCurrentDisplayMode() {
        if (!this.modified) {
            return this.currentDisplayMode;
        } else {
            throw new IllegalStateException("You must apply the changes first");
        }
    }

    @Override
    public AspectRatio getCurrentAspectRatio() {
        if (!this.modified) {
            return this.currentAspectRatio;
        } else {
            throw new IllegalStateException("You must apply the changes first");
        }
    }

    @Override
    public RoomAspectRatio getScaledRoomAspectRatio() {
        if (!this.modified) {
            return this.scaledAspectRatio;
        } else {
            throw new IllegalStateException("You must apply the changes first");
        }
    }

    @Override
    public void setDisplayMode(final DisplayMode mode) {
        if (getSupportedDisplayModes().contains(mode)) {
            this.currentDisplayMode = mode;
            this.currentAspectRatio = findAspectRatioFromDisplayMode(mode);
            this.scaledAspectRatio = new ScaledRoomAspectRatio(this.currentAspectRatio.getRoomAspectRatio(),
                    getScaleFactor());
            this.modified = true;
        } else {
            throw new IllegalArgumentException("The specified display mode is't supported");
        }
    }

    @Override
    public boolean isFullscreen() {
        if (!this.modified) {
            return this.fullscreen;
        } else {
            throw new IllegalStateException("You must apply the changes first");
        }
    }

    @Override
    public void setFullscreen(final boolean active) {
        this.fullscreen = active;
        this.modified = true;
    }

    @Override
    public void apply() {
        if (this.fullscreen) {
            Gdx.graphics.setFullscreenMode(this.currentDisplayMode);
        } else {
            Gdx.graphics.setWindowedMode(this.currentDisplayMode.width, this.currentDisplayMode.height);
        }
        this.modified = false;
    }

    @Override
    public float getScaleFactor() {
        // Find all the supported aspect ratios, then match the current window
        // resolution to its aspect ratio
        final float windowAspectRatio = (float) this.currentDisplayMode.width / this.currentDisplayMode.height;
        final AspectRatio match = Arrays.asList(AspectRatio.values())
                                        .stream()
                                        .filter(ar -> Math.abs((float) ar.getRoomAspectRatio().getAspectRatioWidth()
                                                / ar.getRoomAspectRatio().getAspectRatioHeight()
                                                - windowAspectRatio) < EPSILON)
                                        .findFirst()
                                        .get(); // A match must always be present
        return (float) this.currentDisplayMode.width / match.getRoomAspectRatio().getOriginalWidth();
    }

    private AspectRatio findAspectRatioFromDisplayMode(final DisplayMode mode) {
        final float modeAspectRatio = (float) mode.width / mode.height;
        return Arrays.asList(AspectRatio.values())
                     .stream()
                     .filter(ar -> Math.abs((float) ar.getRoomAspectRatio().getAspectRatioWidth()
                             / ar.getRoomAspectRatio().getAspectRatioHeight() - modeAspectRatio) < EPSILON)
                     .findFirst()
                     .get();
    }
}
