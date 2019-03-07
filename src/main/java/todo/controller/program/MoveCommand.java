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
    public void execute() {
        super.execute();
        this.receiver.move(this.from, this.to);
    }

    @Override
    public void unexecute() {
        super.unexecute();
        this.receiver.move(this.to, this.from);
    }

}
