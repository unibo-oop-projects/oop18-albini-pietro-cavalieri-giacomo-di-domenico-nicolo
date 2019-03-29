package todo.drawables.level.ui;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

import todo.vm.instructions.Instruction;

public class TemplateInstructionActor implements InstructionActor {

    private static final float WIDTH_HEIGHT_RATIO = 0.25f;
    private static final float FONT_HEIGHT_RATIO = 0.5f;
    private static final float PAD_LEFTRIGHT = 8f;
    private static final float PAD_UPDOWN = 4f;

    private final Class<? extends Instruction> instructionClass;
    private final Container<TextButton> btn;
    private final FreeTypeFontGenerator fontGenerator;
    private final NinePatch image;
    private final FileHandle fontFile;
    private final String text;
    private final float width;

    public TemplateInstructionActor(final Class<? extends Instruction> instructionClass, final NinePatch image,
            final FileHandle fontFile, final String text, final float width) {
        // Save the constructor's parameters
        this.instructionClass = instructionClass;
        this.image = image;
        this.fontFile = fontFile;
        this.text = text;
        this.width = width;

        // Load the font file and size it accordingly
        this.fontGenerator = new FreeTypeFontGenerator(fontFile);
        final FreeTypeFontParameter fontParams = new FreeTypeFontParameter();
        fontParams.size = (int) (width * WIDTH_HEIGHT_RATIO * FONT_HEIGHT_RATIO);

        final NinePatchDrawable drawable = new NinePatchDrawable(image);
        final TextButtonStyle style = new TextButtonStyle(drawable, drawable, drawable,
                this.fontGenerator.generateFont(fontParams));

        // Make the button and size it
        this.btn = new Container<>(new TextButton(text, style));
        this.btn.width(width - 16)
                .height(width * WIDTH_HEIGHT_RATIO)
                .pad(PAD_UPDOWN, PAD_LEFTRIGHT, PAD_UPDOWN, PAD_LEFTRIGHT);
        this.btn.setDebug(true, true);
    }

    @Override
    public Actor getActor() {
        return this.btn;
    }

    @Override
    public Class<? extends Instruction> getInstructionClass() {
        return this.instructionClass;
    }

    @Override
    public void dispose() {
        this.fontGenerator.dispose();
    }

    @Override
    public InstructionActor copy() {
        return new TemplateInstructionActor(this.instructionClass, this.image, this.fontFile, this.text, this.width);
    }
}
