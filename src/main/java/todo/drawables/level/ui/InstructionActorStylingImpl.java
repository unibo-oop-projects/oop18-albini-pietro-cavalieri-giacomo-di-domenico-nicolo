package todo.drawables.level.ui;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.badlogic.gdx.graphics.g2d.NinePatch;

import todo.vm.instructions.Add;
import todo.vm.instructions.CopyFrom;
import todo.vm.instructions.CopyTo;
import todo.vm.instructions.Decr;
import todo.vm.instructions.Incr;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.JumpNegative;
import todo.vm.instructions.JumpZero;
import todo.vm.instructions.Output;
import todo.vm.instructions.Sub;

/**
 * This class sets the default styling for the buttons.
 */
public class InstructionActorStylingImpl implements InstructionActorStyling {
    private final Map<Class<? extends Instruction>, NinePatch> classToPatch;
    private final Map<Class<? extends Instruction>, String> classToName;
    private final List<Class<? extends Instruction>> classOrder;

    public InstructionActorStylingImpl() {
        this.classToPatch = new HashMap<>();
        this.classToName = new HashMap<>();
        this.classOrder = new ArrayList<>();
        initClassToPatchMap();
        initClassToNameMap();
        initClassOrder();
    }

    @Override
    public NinePatch patchFromClass(final Class<? extends Instruction> instructionClass) {
        return this.classToPatch.get(Objects.requireNonNull(instructionClass));
    }

    @Override
    public String nameFromClass(final Class<? extends Instruction> instructionClass) {
        return this.classToName.get(Objects.requireNonNull(instructionClass));
    }

    @Override
    public List<Class<? extends Instruction>> getInstructionActorOrder() {
        return Collections.unmodifiableList(this.classOrder);
    }

    private void initClassToPatchMap() {
        this.classToPatch.put(Input.class, UIConstants.GREEN_BUTTON_PATCH);
        this.classToPatch.put(Output.class, UIConstants.GREEN_BUTTON_PATCH);
        this.classToPatch.put(CopyFrom.class, UIConstants.RED_BUTTON_PATCH);
        this.classToPatch.put(CopyTo.class, UIConstants.RED_BUTTON_PATCH);
        this.classToPatch.put(Add.class, UIConstants.BROWN_BUTTON_PATCH);
        this.classToPatch.put(Sub.class, UIConstants.BROWN_BUTTON_PATCH);
        this.classToPatch.put(Incr.class, UIConstants.BROWN_BUTTON_PATCH);
        this.classToPatch.put(Decr.class, UIConstants.BROWN_BUTTON_PATCH);
        this.classToPatch.put(Jump.class, UIConstants.BLUE_BUTTON_PATCH);
        this.classToPatch.put(JumpZero.class, UIConstants.BLUE_BUTTON_PATCH);
        this.classToPatch.put(JumpNegative.class, UIConstants.BLUE_BUTTON_PATCH);
    }

    private void initClassToNameMap() {
        this.classToName.put(Input.class, "Input");
        this.classToName.put(Output.class, "Output");
        this.classToName.put(CopyFrom.class, "CopyFrom");
        this.classToName.put(CopyTo.class, "CopyTo");
        this.classToName.put(Add.class, "Add");
        this.classToName.put(Sub.class, "Sub");
        this.classToName.put(Incr.class, "Incr");
        this.classToName.put(Decr.class, "Decr");
        this.classToName.put(Jump.class, "Jump");
        this.classToName.put(JumpZero.class, "Jump if zero");
        this.classToName.put(JumpNegative.class, "Jump if neg");
    }

    private void initClassOrder() {
        this.classOrder.add(Input.class);
        this.classOrder.add(Output.class);
        this.classOrder.add(CopyFrom.class);
        this.classOrder.add(CopyTo.class);
        this.classOrder.add(Add.class);
        this.classOrder.add(Sub.class);
        this.classOrder.add(Incr.class);
        this.classOrder.add(Decr.class);
        this.classOrder.add(Jump.class);
        this.classOrder.add(JumpZero.class);
        this.classOrder.add(JumpNegative.class);
    }
}
