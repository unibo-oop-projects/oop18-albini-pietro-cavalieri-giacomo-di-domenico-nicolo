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
    private static ResolutionManager INSTANCE = null;

    public static ResolutionManager getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ResolutionManagerImpl();
        }
        return INSTANCE;
    }

    private State state;
    private AspectRatio currentAspectRatio;
    private RoomAspectRatio scaledAspectRatio;
    private final List<Float> aspectRatios;

    private ResolutionManagerImpl() {
        // TODO read config from file?
        this.state = new State();
        this.currentAspectRatio = AspectRatio.SIXTEEN_NINTHS;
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
        return this.state.displayMode;
    }

    @Override
    public AspectRatio getCurrentAspectRatio() {
        return this.currentAspectRatio;
    }

    @Override
    public RoomAspectRatio getScaledRoomAspectRatio() {
        return this.scaledAspectRatio;
    }

    @Override
    public boolean isFullscreen() {
        return this.state.fullscreen;
    }

    @Override
    public ResolutionUpdater update() {
        // Return a clone of the current state, so that changes are not immediately
        // reflected in this instance. Changes will be reflected only when the caller
        // calls the apply method.
        return new State(this.state.fullscreen, this.state.displayMode);
    }

    @Override
    public float getScaleFactor() {
        return (float) this.state.displayMode.width / this.currentAspectRatio.getRoomAspectRatio().getOriginalWidth();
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

    private class State implements ResolutionUpdater {
        private boolean fullscreen;
        private DisplayMode displayMode;

        private State() {
            this.fullscreen = true;
            this.displayMode = Gdx.graphics.getDisplayMode();
        }

        private State(final boolean fullscreen, final DisplayMode displayMode) {
            this.fullscreen = fullscreen;
            this.displayMode = displayMode;
        }

        @Override
        public ResolutionUpdater setDisplayMode(final DisplayMode mode) {
            Checks.require(getSupportedDisplayModes().contains(Objects.requireNonNull(mode)),
                    IllegalArgumentException.class, "The specified display mode is't supported");
            this.displayMode = Objects.requireNonNull(mode);
            return this;
        }

        @Override
        public ResolutionUpdater setFullscreen(final boolean active) {
            this.fullscreen = active;
            return this;
        }

        @Override
        public void apply() {
            final ResolutionManagerImpl parent = ResolutionManagerImpl.this;
            parent.currentAspectRatio = findAspectRatioFromDisplayMode(this.displayMode);
            parent.scaledAspectRatio = new ScaledRoomAspectRatio(parent.currentAspectRatio.getRoomAspectRatio(),
                    getScaleFactor());
            if (this.fullscreen) {
                Gdx.graphics.setFullscreenMode(this.displayMode);
            } else {
                Gdx.graphics.setWindowedMode(this.displayMode.width, this.displayMode.height);
            }
            parent.state = this;
        }
    }
}
