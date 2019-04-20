package todo.level.inputs;

import java.util.List;

import todo.vm.Value;

public interface InputModifier {
    /**
     * Modifies the wrapped {@link Input}
     */
    public void update();

    /**
     * @param values the values to be modified by this modifier
     */
    public void setInitialValues(List<Value> values);
}
