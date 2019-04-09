package todo.drawables.level.ui;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.VerticalGroup;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop;

import todo.controller.program.Program;
import todo.launcher.LauncherOptions;
import todo.rooms.RoomController;
import todo.vm.instructions.Instruction;

public class ProgramUIImpl implements ProgramUI {
    private static final float UI_TO_SCREEN_WIDTH = 0.33f;
    private static final float BOUNDS_DROP_ZONE_HEIGHT = Gdx.graphics.getHeight() / 2;
    private static final int DRAG_TIME = 50;

    private final VerticalGroup programGroup;
    private final RoomController roomController;
    private final DragAndDrop dragAndDrop;
    private final LowLevelProgramInstructionActorContainer programContainer;
    private final InstructionActorFactory templateFactory;
    private final ProgramInstructionActorFactory programFactory;
    private final ActorHolder firstDropZone;
    private final ActorHolder lastDropZone;
    private final LabelsGenerator labelsGenerator;
    private final Skin skin;

    public ProgramUIImpl(final RoomController roomController, final Stage stage) {
        // Get the UI width and create the buttons styling and factories
        final float uiWidth = Gdx.graphics.getWidth() * UI_TO_SCREEN_WIDTH;
        final InstructionActorStyling instructionStyling = new InstructionActorStylingImpl();
        this.labelsGenerator = new LabelsGeneratorImpl();
        this.templateFactory = new DraggableTemplateInstructionActorFactory(instructionStyling, this, uiWidth / 2);
        final List<Integer> addressSpace = Stream.iterate(1, i -> i + 1)
                                                 .limit(roomController.getLevelController()
                                                                      .getLevelMemoryAddresses()
                                                                      .size())
                                                 .collect(Collectors.toList());
        this.programFactory = new ProgramInstructionActorFactoryImpl(instructionStyling, this, uiWidth / 2,
                addressSpace, () -> this.labelsGenerator.next());
        // Get the room controller and create the program container
        this.roomController = Objects.requireNonNull(roomController);
        this.programContainer = new ProgramInstructionActorContainerImpl(
                roomController.getLevelController().getProgram());
        // Make the skin for some trivial textures
        this.skin = new Skin();
        this.skin.add("ui-bg", new Texture(Gdx.files.internal("assets/ui-bg.png")));
        this.skin.add("play", new Texture(Gdx.files.internal("assets/buttons/play.png")));
        this.skin.add("stop", new Texture(Gdx.files.internal("assets/buttons/stop.png")));
        // Make the drag and drop and the delete zone
        this.dragAndDrop = new DragAndDrop();
        this.dragAndDrop.setDragTime(DRAG_TIME);
        final ActorHolder deleteDropZone = new DeleteDropZone(this);
        // Create the main layout table that takes the whole window;
        // the program UI takes the final third of the window
        final Table table = new Table();
        table.setBounds(0f, 0f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        table.add(deleteDropZone.getActor())
             .width(Gdx.graphics.getWidth() - uiWidth)
             .height(Gdx.graphics.getHeight())
             .left()
             .grow();
        // Divide the program UI in two
        final Table innerTable = new Table();
        innerTable.setWidth(uiWidth);
        innerTable.setHeight(Gdx.graphics.getHeight());
        table.add(innerTable).width(uiWidth).height(Gdx.graphics.getHeight()).right().expand();
        innerTable.setBackground(this.skin.getDrawable("ui-bg"));
        // Create the commands group, where all the possible instructions are present
        final VerticalGroup commandsGroup = new VerticalGroup();
        commandsGroup.setWidth(uiWidth / 2);
        final List<Class<? extends Instruction>> instructionsOrder = instructionStyling.getInstructionActorOrder()
                                                                                       .stream()
                                                                                       .filter(c -> roomController.getLevelController()
                                                                                                                  .getLevelAllowedInstructions()
                                                                                                                  .contains(
                                                                                                                          c))
                                                                                       .collect(Collectors.toList());
        for (final Class<? extends Instruction> instruction : instructionsOrder) {
            final InstructionActor commandsButton = this.templateFactory.fromInstructionClass(instruction);
            commandsGroup.addActor(commandsButton.getActor());
        }
        innerTable.add(commandsGroup).width(uiWidth / 2).expand();
        // Create the program group, where the user will drop the instructions to build
        // the program
        this.programGroup = new VerticalGroup();
        this.firstDropZone = new FirstBoundsDropZone(this, uiWidth / 2, BOUNDS_DROP_ZONE_HEIGHT);
        this.lastDropZone = new LastBoundsDropZone(this, uiWidth / 2, BOUNDS_DROP_ZONE_HEIGHT);
        this.programGroup.addActor(this.firstDropZone.getActor());
        this.programGroup.addActor(this.lastDropZone.getActor());
        final ScrollPane programPane = new ScrollPane(this.programGroup);
        innerTable.add(programPane).width(innerTable.getWidth() / 2).expand();

        if (LauncherOptions.getInstance().isDebugModeEnabled()) {
            table.setDebug(true, true);
        }
        Objects.requireNonNull(stage).addActor(table);
    }

    @Override
    public DragAndDrop getDragAndDrop() {
        return this.dragAndDrop;
    }

    @Override
    public ProgramInstructionActorContainer getProgramInstructionActorContainer() {
        return this.programContainer;
    }

    @Override
    public InstructionActorFactory getTemplateActorFactory() {
        return this.templateFactory;
    }

    @Override
    public ProgramInstructionActorFactory getProgramActorFactory() {
        return this.programFactory;
    }

    @Override
    public void refresh() {
        // Scan the program instruction actors for the ones that correspond to a jump or
        // a jump target,
        // and save the labels order
        final List<Integer> jumpLabelsOrder = this.programContainer.getAll()
                                                                   .stream()
                                                                   .filter(a -> a instanceof LabelledProgramInstructionActor)
                                                                   .map(a -> ((LabelledProgramInstructionActor) a).getLabel())
                                                                   .distinct()
                                                                   .collect(Collectors.toList());
        // Clear the container and create the new actors from the instructions in the
        // program
        final Program program = this.roomController.getLevelController().getProgram();
        final List<Instruction> instructions = program.getInstructions();
        int index = 0;
        this.labelsGenerator.setFirstElements(jumpLabelsOrder);
        this.labelsGenerator.reset();
        this.programFactory.reset();
        this.programContainer.clear();
        for (final Instruction instruction : instructions) {
            if (this.programFactory.getSupportedInstructionClasses().contains(instruction.getClass())) {
                final ProgramInstructionActor actorToAdd = this.programFactory.fromInstruction(instruction);
                this.programContainer.addActor(actorToAdd, index);
                index++;
            }
        }
        // Move the actors to their locations according to the program
        final Map<ProgramInstructionActor, Integer> actorsToPositions = this.programContainer.getAll()
                                                                                             .stream()
                                                                                             .collect(Collectors.toMap(
                                                                                                     Function.identity(),
                                                                                                     a -> program.getInstructionIndex(
                                                                                                             a.getInstruction())));
        this.programContainer.moveToMatchPositions(actorsToPositions);
        // Add the actors from the container to the program group
        this.programGroup.clear();
        this.programGroup.addActor(this.firstDropZone.getActor());
        this.programContainer.getAll().forEach(a -> this.programGroup.addActor(a.getActor()));
        this.programGroup.addActor(this.lastDropZone.getActor());
    }

    @Override
    public void dispose() {
        this.skin.dispose();
    }
}
