package todo.drawables.screens;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics.DisplayMode;

import todo.utils.Checks;

public class ResolutionManagerImpl implements ResolutionManager {

    private static final float EPSILON = 0.001f;
    private static final String UNSAVED_CHANGES_ERROR = "You must apply the changes first";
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
    private final List<Float> aspectRatios;

    private ResolutionManagerImpl() {
        // TODO read config from file?
        this.fullscreen = false;
        this.currentAspectRatio = AspectRatio.SIXTEEN_NINTHS;
        this.currentDisplayMode = Gdx.graphics.getDisplayMode();
        this.scaledAspectRatio = new ScaledRoomAspectRatio(this.currentAspectRatio.getRoomAspectRatio(),
                getScaleFactor());
        this.aspectRatios = Arrays.asList(AspectRatio.values())
                                  .stream()
                                  .map(ar -> (float) ar.getRoomAspectRatio().getAspectRatioWidth()
                                          / ar.getRoomAspectRatio().getAspectRatioHeight())
                                  .collect(Collectors.toList());
    }

    @Override
    public List<DisplayMode> getSupportedDisplayModes() {
        // Find every display mode that has a supported aspect ratio
        return Arrays.asList(Gdx.graphics.getDisplayModes())
                     .stream()
                     .filter(dm -> this.aspectRatios.stream()
                                                    .anyMatch(ar -> Math.abs(
                                                            (float) dm.width / dm.height - ar) < EPSILON))
                     .collect(Collectors.toList());
    }

    @Override
    public DisplayMode getCurrentDisplayMode() {
        Checks.require(!this.modified, IllegalStateException.class, UNSAVED_CHANGES_ERROR);
        return this.currentDisplayMode;
    }

    @Override
    public AspectRatio getCurrentAspectRatio() {
        Checks.require(!this.modified, IllegalStateException.class, UNSAVED_CHANGES_ERROR);
        return this.currentAspectRatio;
    }

    @Override
    public RoomAspectRatio getScaledRoomAspectRatio() {
        Checks.require(!this.modified, IllegalStateException.class, UNSAVED_CHANGES_ERROR);
        return this.scaledAspectRatio;
    }

    @Override
    public void setDisplayMode(final DisplayMode mode) {
        Checks.require(getSupportedDisplayModes().contains(Objects.requireNonNull(mode)),
                IllegalArgumentException.class, "The specified display mode is't supported");
        this.currentDisplayMode = mode;
        this.currentAspectRatio = findAspectRatioFromDisplayMode(mode);
        this.scaledAspectRatio = new ScaledRoomAspectRatio(this.currentAspectRatio.getRoomAspectRatio(),
                getScaleFactor());
        this.modified = true;
    }

    @Override
    public boolean isFullscreen() {
        Checks.require(!this.modified, IllegalStateException.class, UNSAVED_CHANGES_ERROR);
        return this.fullscreen;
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
        return (float) this.currentDisplayMode.width / this.currentAspectRatio.getRoomAspectRatio().getOriginalWidth();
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
