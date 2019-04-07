package todo.drawables.level.ui;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.VerticalGroup;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop;

import todo.launcher.LauncherOptions;
import todo.rooms.RoomController;
import todo.vm.instructions.Instruction;

public class ProgramUIImpl implements ProgramUI {
    private static final float UI_TO_SCREEN_WIDTH = 0.33f;
    private static final float BOUNDS_DROP_ZONE_HEIGHT = 256f;
    private static final int DRAG_TIME = 50;

    private final Stage stage;
    private final VerticalGroup programGroup;
    private final RoomController roomController;
    private final DragAndDrop dragAndDrop;
    private final ProgramInstructionActorContainer programContainer;
    private final InstructionActorFactory<InstructionActor> templateFactory;
    private final InstructionActorFactory<ProgramInstructionActor> programFactory;
    private final ActorHolder firstDropZone;
    private final ActorHolder lastDropZone;

    public ProgramUIImpl(final RoomController roomController) {
        // Get the UI width and create the buttons styling and factories
        final float uiWidth = Gdx.graphics.getWidth() * UI_TO_SCREEN_WIDTH;
        final InstructionActorStyling instructionStyling = new InstructionActorStylingImpl();
        this.templateFactory = new TemplateInstructionActorFactory(uiWidth / 2, instructionStyling);
        this.programFactory = new ProgramInstructionActorFactory(uiWidth / 2, instructionStyling,
                Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
        // Get the room controller and create the program container
        this.roomController = Objects.requireNonNull(roomController);
        this.programContainer = new ProgramInstructionActorContainerImpl(this::addProgramInstructionActor,
                this::moveProgramInstructionActor, this::deleteProgramInstructionActor);
        // Create the UI
        this.stage = new Stage();
        Gdx.input.setInputProcessor(this.stage);
        // Make the skin for some trivial textures
        final Skin skin = new Skin();
        skin.add("ui-bg", new Texture(Gdx.files.internal("assets/ui-bg.png")));
        skin.add("play", new Texture(Gdx.files.internal("assets/buttons/play.png")));
        skin.add("stop", new Texture(Gdx.files.internal("assets/buttons/stop.png")));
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
        innerTable.setBackground(skin.getDrawable("ui-bg"));
        // Create the commands group, where all the possible instructions are present
        final VerticalGroup commandsGroup = new VerticalGroup();
        commandsGroup.setWidth(uiWidth / 2);
        final List<Class<? extends Instruction>> instructionsOrder = instructionStyling.getInstructionActorOrder();
        for (final Class<? extends Instruction> instruction : instructionsOrder) {
            final List<InstructionActor> commandsButtons = this.templateFactory.fromInstruction(instruction);
            for (final InstructionActor btn : commandsButtons) {
                commandsGroup.addActor(new DraggableInstructionActor(btn, this).getActor());
            }
        }
        innerTable.add(commandsGroup).width(uiWidth / 2).expand();
        // Create the program group, where the user will drop the instructions to build
        // the program
        this.programGroup = new VerticalGroup();
        this.firstDropZone = new FirstBoundsDropZone(this, uiWidth / 2, BOUNDS_DROP_ZONE_HEIGHT);
        this.lastDropZone = new LastBoundsDropZone(this, uiWidth / 2, BOUNDS_DROP_ZONE_HEIGHT);
        this.programGroup.addActor(this.firstDropZone.getActor());
        this.programGroup.addActor(this.lastDropZone.getActor());
        final ScrollPane pane = new ScrollPane(this.programGroup);
        innerTable.add(pane).width(innerTable.getWidth() / 2).expand();

        if (LauncherOptions.getInstance().isDebugModeEnabled()) {
            table.setDebug(true, true);
        }
        this.stage.addActor(table);
    }

    @Override
    public Stage getStage() {
        return this.stage;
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
    public InstructionActorFactory<InstructionActor> getTemplateActorFactory() {
        return this.templateFactory;
    }

    @Override
    public InstructionActorFactory<ProgramInstructionActor> getProgramActorFactory() {
        return this.programFactory;
    }

    private void addProgramInstructionActor(final ProgramInstructionActor actor, final int position) {
        // Take into account the first drop zone, so add 1 to the position to make sure
        // the drop zone is always on top
        this.programGroup.addActorAt(position + 1, actor.getActor());
        this.roomController.onAddProgramInstructionActor(actor, position);
    }

    private void moveProgramInstructionActor(final ProgramInstructionActor actor, final int newPosition) {
        this.programGroup.removeActor(actor.getActor());
        this.programGroup.addActorAt(newPosition + 1, actor.getActor());
        this.roomController.onMoveProgramInstructionActor(actor, newPosition);
    }

    private void deleteProgramInstructionActor(final ProgramInstructionActor actor) {
        this.programGroup.removeActor(actor.getActor());
        this.roomController.onDeleteProgramInstructionActor(actor);
    }
}
