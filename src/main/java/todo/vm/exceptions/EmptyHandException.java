package todo.vm.exceptions;

public class EmptyHandException extends VmRuntimeException {
    private static final long serialVersionUID = -8120785508084093955L;

    public EmptyHandException() {
        super();
    }

    @Override
    public String toString() {
        return "You can't output an empty value!";
    }
}
