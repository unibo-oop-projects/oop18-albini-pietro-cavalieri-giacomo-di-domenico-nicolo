package todo.drawables.level.ui;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.VerticalGroup;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Payload;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Source;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.Target;

import todo.rooms.RoomController;
import todo.vm.instructions.Instruction;

public class ProgramUIImpl implements ProgramUI {
    private final Stage stage;
    private final VerticalGroup programGroup;
    private final RoomController roomController;
    private final DragAndDrop dragAndDrop;
    private final ProgramInstructionActorContainer programContainer;

    public ProgramUIImpl(final RoomController roomController) {
        final InstructionActorStyling instructionStyling = new InstructionActorStylingImpl();
        this.roomController = Objects.requireNonNull(roomController);
        this.programContainer = new ProgramInstructionActorContainerImpl(this::addProgramInstructionActor,
                this::moveProgramInstructionActor, this::deleteProgramInstructionActor);
        this.stage = new Stage();
        Gdx.input.setInputProcessor(this.stage);

        final Skin skin = new Skin();
        skin.add("ui-bg", new Texture(Gdx.files.internal("assets/ui-bg.png")));
        skin.add("placeholder", new Texture(Gdx.files.internal("assets/wall.png")));

        this.dragAndDrop = new DragAndDrop();

        final Table table = new Table();
        table.setBounds(Gdx.graphics.getWidth() * 0.67f, 0, Gdx.graphics.getWidth() * 0.33f, Gdx.graphics.getHeight());
        table.setBackground(skin.getDrawable("ui-bg"));

        final VerticalGroup commandsGroup = new VerticalGroup();
        commandsGroup.setWidth(table.getWidth() / 2);
        final InstructionActorFactory<InstructionActor> templateFactory = new TemplateInstructionActorFactory(
                table.getWidth() / 2, instructionStyling);
        final InstructionActorFactory<ProgramInstructionActor> programFactory = new ProgramInstructionActorFactory(
                table.getWidth() / 2, instructionStyling);
        final List<Class<? extends Instruction>> instructionsOrder = instructionStyling.getInstructionActorOrder();
        for (final Class<? extends Instruction> instruction : instructionsOrder) {
            final List<InstructionActor> commandsButtons = templateFactory.fromInstruction(instruction);
            for (final InstructionActor btn : commandsButtons) {
                commandsGroup.addActor(new DraggableInstructionActor(btn, this.dragAndDrop).getActor());
            }
        }
        table.add(commandsGroup).width(table.getWidth() / 2).expand();

        this.programGroup = new VerticalGroup();
        final Image img = new Image(skin.getDrawable("placeholder"));
        this.programGroup.addActor(img);
        final ScrollPane pane = new ScrollPane(this.programGroup);
        table.add(pane).width(table.getWidth() / 2).expand();

        table.setDebug(true, true);
        this.stage.addActor(table);

        this.dragAndDrop.addTarget(new Target(img) {
            @Override
            public boolean drag(final Source source, final Payload payload, final float x, final float y,
                    final int pointer) {
                return !((DragPayload) payload.getObject()).getProgramActor().isPresent();
            }

            @Override
            public void drop(final Source source, final Payload payload, final float x, final float y,
                    final int pointer) {
                final DragPayload dragPayload = (DragPayload) payload.getObject();
                System.out.println("Dropped");
                final List<ProgramInstructionActor> programActors = programFactory.fromInstruction(
                        dragPayload.getInstructionClass())
                                                                                  .stream()
                                                                                  .map(a -> new DraggableProgramInstructionActor(
                                                                                          a, ProgramUIImpl.this,
                                                                                          programFactory))
                                                                                  .collect(Collectors.toList());
                ProgramUIImpl.this.programContainer.addGroup(programActors, 0);
                ProgramUIImpl.this.programGroup.removeActor(img);
            }
        });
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

    private void addProgramInstructionActor(final ProgramInstructionActor actor, final int position) {
        this.programGroup.addActorAt(position, actor.getActor());
        this.roomController.onAddProgramInstructionActor(actor, position);
    }

    private void moveProgramInstructionActor(final ProgramInstructionActor actor, final int newPosition) {
        this.programGroup.removeActor(actor.getActor());
        this.programGroup.addActorAt(newPosition, actor.getActor());
        this.roomController.onMoveProgramInstructionActor(actor, newPosition);
    }

    private void deleteProgramInstructionActor(final ProgramInstructionActor actor) {
        this.programGroup.removeActor(actor.getActor());
        this.roomController.onDeleteProgramInstructionActor(actor);
    }
}
