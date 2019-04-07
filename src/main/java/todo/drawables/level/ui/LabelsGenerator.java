package todo.drawables.level.ui;

import java.util.Iterator;
import java.util.List;

interface LabelsGenerator extends Iterator<Integer> {
    void reset();

    void setFirstElements(List<Integer> elements);
}
