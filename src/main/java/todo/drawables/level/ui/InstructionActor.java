package todo.drawables.level.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;

import todo.vm.instructions.Instruction;

/**
 * This interface represents an instruction actor, which encapsulates a GDX
 * button.
 */
public interface InstructionActor {
    /**
     * @return the actor to be added to GDX
     */
    Actor getActor();

    /**
     * @return the class of the instruction associated to this button
     */
    Class<? extends Instruction> getInstructionClass();

    /**
     * Called when destroying, to dispose of any loaded resources that need to be
     * manually freed.
     */
    void dispose();

    /**
     * @return a copy of the object
     */
    InstructionActor copy();
}
