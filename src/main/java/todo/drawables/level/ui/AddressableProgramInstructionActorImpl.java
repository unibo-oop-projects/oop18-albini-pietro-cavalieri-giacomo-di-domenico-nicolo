package todo.drawables.level.ui;

import java.util.function.Function;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

import todo.vm.instructions.Instruction;

/**
 * This class represents an implementation of the
 * {@link AddressableProgrmInstructionActor} interface.
 */
public class AddressableProgramInstructionActorImpl extends BaseInstructionActor
        implements AddressableProgramInstructionActor {
    private Function<Integer, Instruction> instructionFunction;
    private Instruction instruction;
    private int address;
    private TextButton addressButton;

    AddressableProgramInstructionActorImpl(final Function<Integer, Instruction> instructionFunction,
            final NinePatch image, final String text, final float width, final int defaultAddress) {
        super(instructionFunction.apply(0).getClass(), image, UIConstants.ARIAL_FILE, text, width);
        this.address = defaultAddress;
        this.instruction = instructionFunction.apply(this.address);
    }

    @Override
    public InstructionActor copy() {
        return new AddressableProgramInstructionActorImpl(this.instructionFunction, super.getImage(), super.getText(),
                super.getWidth(), this.address);
    }

    @Override
    public Instruction getInstruction() {
        return this.instruction;
    }

    @Override
    public int getMemoryAddress() {
        return this.address;
    }

    @Override
    public void setMemoryAddress(final int address) {
        this.address = address;
        this.instruction = this.instructionFunction.apply(this.address);
        this.addressButton.setText(Integer.toString(this.address));
    }

    @Override
    protected TextButton additionalBuild(final TextButton btn, final float width) {
        // Create the font generator
        final FreeTypeFontGenerator fontGenerator = new FreeTypeFontGenerator(UIConstants.ARIAL_FILE);
        final FreeTypeFontParameter fontParams = new FreeTypeFontParameter();
        fontParams.color = Color.BLACK;
        fontParams.size = (int) (width * BaseInstructionActor.WIDTH_HEIGHT_RATIO
                * BaseInstructionActor.FONT_HEIGHT_RATIO * 0.5f);
        // Make the inner image with the address
        final NinePatchDrawable whiteDrawable = new NinePatchDrawable(UIConstants.WHITE_BUTTON_PATCH);
        final TextButtonStyle parameterStyle = new TextButtonStyle(whiteDrawable, whiteDrawable, whiteDrawable,
                fontGenerator.generateFont(fontParams));
        this.addressButton = new TextButton(Integer.toString(this.address), parameterStyle);
        btn.add(this.addressButton).expand().pad(8f).center().right();
        fontGenerator.dispose();
        // Add the listener to the button
        btn.addListener(new ChangeListener() {
            @Override
            public void changed(final ChangeEvent event, final Actor actor) {
                actor.setColor(Color.GRAY);
            }
        });
        return this.addressButton;
    }
}
