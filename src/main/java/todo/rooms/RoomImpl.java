package todo.rooms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import com.badlogic.gdx.math.Vector2;

import todo.drawables.screens.ResolutionManagerImpl;
import todo.drawables.screens.RoomAspectRatio;
import todo.entities.level.Floor;
import todo.entities.level.FloorImpl;
import todo.entities.level.InputBelt;
import todo.entities.level.InputBeltImpl;
import todo.entities.level.MemoryArea;
import todo.entities.level.MemoryAreaImpl;
import todo.entities.level.OutputBelt;
import todo.entities.level.OutputBeltImpl;
import todo.entities.level.Player;
import todo.entities.level.PlayerImpl;
import todo.entities.level.ValueBox;
import todo.utils.Checks;

public final class RoomImpl implements Room {

    private final RoomAspectRatio aspectRatio;
    private final Floor floor;
    private final InputBelt inputBelt;
    private final OutputBelt outputBelt;
    private Optional<MemoryArea> memoryArea;
    private final Player player;

    private RoomImpl(final List<ValueBox> input, final int memoryAreaWidth, final int memoryAreaHeight) {
        this.aspectRatio = ResolutionManagerImpl.getInstance().getScaledRoomAspectRatio();
        final Vector2 playerStartingPosition = this.aspectRatio.getInputBeltResolution()
                                                               .getFrom()
                                                               .add(this.aspectRatio.getOutputBeltResolution().getTo())
                                                               .scl(0.5f);
        final float beltHorizontalMargin = 16f;
        final float beltVerticalMargin = this.aspectRatio.getValueBoxSize() + 16f;
        this.player = new PlayerImpl.Builder().position(playerStartingPosition).build();
        this.floor = new FloorImpl.Builder().position(this.aspectRatio.getFloorPosition())
                                            .size(this.aspectRatio.getFloorWidth(), this.aspectRatio.getFloorHeight())
                                            .build();
        this.inputBelt = new InputBeltImpl.Builder().position(this.aspectRatio.getInputBeltResolution().getFrom())
                                                    .endPosition(this.aspectRatio.getInputBeltResolution().getTo())
                                                    .valueBoxBoundaries(beltHorizontalMargin, beltVerticalMargin)
                                                    .valueBoxes(input)
                                                    .build();
        this.outputBelt = new OutputBeltImpl.Builder().position(this.aspectRatio.getOutputBeltResolution().getFrom())
                                                      .endPosition(this.aspectRatio.getOutputBeltResolution().getTo())
                                                      .valueBoxBoundaries(beltHorizontalMargin, beltVerticalMargin)
                                                      .build();
        if (memoryAreaWidth > 0 && memoryAreaHeight > 0) {
            final Vector2 memoryAreaPosition = this.aspectRatio.getFloorPosition()
                                                               .add(this.aspectRatio.getFloorWidth() / 2,
                                                                       this.aspectRatio.getFloorHeight() / 2);
            this.memoryArea = Optional.of(new MemoryAreaImpl.Builder().position(memoryAreaPosition)
                                                                      .size(memoryAreaHeight, memoryAreaWidth)
                                                                      .build());
        } else {
            this.memoryArea = Optional.empty();
        }
    }

    @Override
    public Floor getFloor() {
        return this.floor;
    }

    @Override
    public InputBelt getInputBelt() {
        return this.inputBelt;
    }

    @Override
    public OutputBelt getOutputBelt() {
        return this.outputBelt;
    }

    @Override
    public Optional<MemoryArea> getMemoryArea() {
        return this.memoryArea;
    }

    @Override
    public Player getPlayer() {
        return this.player;
    }

    public static final class Builder implements RoomBuilder {
        private int memoryAreaWidth;
        private int memoryAreaHeight;
        private final List<ValueBox> initialInput;

        public Builder() {
            this.memoryAreaWidth = 0;
            this.memoryAreaHeight = 0;
            this.initialInput = new ArrayList<>();
        }

        @Override
        public RoomBuilder initialInput(final ValueBox... boxes) {
            return initialInput(Arrays.asList(boxes));
        }

        @Override
        public RoomBuilder initialInput(final List<ValueBox> boxes) {
            Checks.requireOnIterable(Objects.requireNonNull(boxes), p -> p != null, IllegalArgumentException.class);
            this.initialInput.addAll(boxes);
            return this;
        }

        @Override
        public RoomBuilder memoryArea(final int width, final int height) {
            this.memoryAreaWidth = width;
            this.memoryAreaHeight = height;
            return this;
        }

        @Override
        public Room build() {
            // Perform sanity checks on memory area width and height
            Checks.require(this.memoryAreaWidth >= 0 && this.memoryAreaHeight >= 0, IllegalArgumentException.class,
                    "Memory area can't be negative");
            Checks.require(this.initialInput.size() > 0, IllegalArgumentException.class, "Input can't be empty");
            return new RoomImpl(this.initialInput, this.memoryAreaWidth, this.memoryAreaHeight);
        }
    }
}
