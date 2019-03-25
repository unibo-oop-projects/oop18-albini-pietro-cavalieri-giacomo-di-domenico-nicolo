package todo.controller.program;

class MoveCommand extends AbstractCommand {
    private final int from;
    private final int to;

    public MoveCommand(final Program program, final int from, final int to) {
        super(program);
        this.from = from;
        this.to = to;
    }

    @Override
    protected void onExecute() {
        this.receiver.move(this.from, this.to);
    }

    @Override
    protected void onUnexecute() {
        this.receiver.move(this.to, this.from);
    }

}
