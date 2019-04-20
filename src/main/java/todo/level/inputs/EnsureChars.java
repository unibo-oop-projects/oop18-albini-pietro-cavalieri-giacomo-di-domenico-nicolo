package todo.level.inputs;

import java.util.Collections;
import java.util.List;
import java.util.Random;

import todo.vm.Value;

public class EnsureChars extends AbstractInputModifier {
    private static final int A = 65;
    private static final int Z = 90;

    public EnsureChars(final int minCount) {
        super(minCount);
    }

    @Override
    protected List<Value> modify(final List<Value> input, final int minCount) {
        input.sort(new ValueComparator());
        for (int i = 0; i < minCount; i++) {
            input.set(i, Value.ascii((char) (new Random().nextInt(Z - A) + A)));
        }
        Collections.shuffle(input);
        return input;
    }

}
