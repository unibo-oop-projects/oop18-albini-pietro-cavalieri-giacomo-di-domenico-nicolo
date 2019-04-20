package todo.level.inputs;

import java.util.Comparator;

import todo.vm.Value;

public class ValueComparator implements Comparator<Value> {

    @Override
    public int compare(final Value o1, final Value o2) {
        if (!o1.isPresent() && o2.isPresent()) {
            return -1;
        }
        if (o1.isPresent() && o2.isPresent()) {
            return 0;
        }
        return 1;
    }

}
