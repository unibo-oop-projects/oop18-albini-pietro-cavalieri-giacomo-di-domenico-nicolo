package todo.drawables.level.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;

import todo.vm.instructions.Instruction;

public interface InstructionActor {
    Actor getActor();

    Class<? extends Instruction> getInstructionClass();

    void dispose();

    InstructionActor copy();
}
