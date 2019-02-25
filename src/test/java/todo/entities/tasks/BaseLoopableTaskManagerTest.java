package todo.entities.tasks;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import org.junit.Before;
import org.junit.Test;

public abstract class BaseLoopableTaskManagerTest<T extends LoopableTaskManager> {
    private final T manager;
    private final int tasksCount;
    private final int loops;
    private StringBuilder resultBuilder;
    private List<LoopableTask> tasks;

    public BaseLoopableTaskManagerTest(final T manager, final int tasksCount, final int loops) {
        this.manager = Objects.requireNonNull(manager);
        if (tasksCount <= 0 || loops <= 0) {
            throw new IllegalArgumentException("Tasks count and loops must be positive");
        }
        this.tasksCount = tasksCount;
        this.loops = loops;
    }

    @Before
    public void setup() {
        this.resultBuilder = new StringBuilder();
        this.tasks = new ArrayList<>();
        for (int i = 0; i < this.tasksCount; i++) {
            this.tasks.add(makeStringBuilderTask(i, this.loops));
        }
    }

    @Test
    public void testInsertion() {
        addAllTasksToManager();
        // The manager must have all of them
        assertEquals(this.tasks.size(), this.manager.getTasksCount());
    }

    @Test
    public void testDeletion() {
        addAllTasksToManager();
        // Remove just one
        this.manager.remove(this.tasks.get(0));
        assertEquals(this.tasks.size() - 1, this.manager.getTasksCount());
    }

    @Test
    public void testSingleTask() {
        // Run the first task until it's over
        this.manager.add(this.tasks.get(0));
        while (this.manager.getTasksCount() > 0) {
            this.manager.tick(1 / 60d);
        }
        // The output produced by the tasks must match the one produced by the template
        // method
        assertEquals(getExpectedSingleTaskOutput(0, this.loops, true), this.resultBuilder.toString());
        // The manager must have no tasks
        assertEquals(0, this.manager.getTasksCount());
    }

    @Test
    public void testPartialSingleTask() {
        this.manager.add(this.tasks.get(0));
        // Simulate half the ticks
        for (int i = 0; i < this.loops / 2; i++) {
            this.manager.tick(1 / 60d);
        }
        // The output produced by the tasks must match the one produced by the template
        // method with no destruction of the task
        assertEquals(getExpectedSingleTaskOutput(0, this.loops / 2, false), this.resultBuilder.toString());
        // The manager must have the task still in its container
        assertEquals(1, this.manager.getTasksCount());
    }

    @Test
    public void testMultipleTasks() {
        addAllTasksToManager();
        // Run them until they are done
        while (this.manager.getTasksCount() > 0) {
            this.manager.tick(1 / 60d);
        }
        assertEquals(getExpectedMultipleTasksOutput(this.tasksCount, this.loops), this.resultBuilder.toString());
    }

    public String getExpectedSingleTaskOutput(final int id, final int loops, final boolean isDone) {
        final StringBuilder result = new StringBuilder();
        // Initialize
        appendWithID(result, id, "I");
        // Tick
        for (int i = 0; i < loops; i++) {
            appendWithID(result, id, "T");
        }
        // Destroy
        if (isDone) {
            appendWithID(result, id, "D");
        }
        return result.toString();
    }

    public abstract String getExpectedMultipleTasksOutput(int tasksCount, int loops);

    protected T getManager() {
        return this.manager;
    }

    protected String getOutputString() {
        return this.resultBuilder.toString();
    }

    protected List<LoopableTask> getGeneratedTasksList() {
        return Collections.unmodifiableList(this.tasks);
    }

    protected void addAllTasksToManager() {
        this.tasks.stream().forEach(t -> this.manager.add(t));
    }

    private LoopableTask makeStringBuilderTask(final int id, final int loops) {
        return new LoopableTask() {
            private final int taskID = id;
            private int count = 0;

            @Override
            public void onInit() {
                appendWithID(BaseLoopableTaskManagerTest.this.resultBuilder, this.taskID, "I");
            }

            @Override
            public void onTick(final double deltaTime) {
                appendWithID(BaseLoopableTaskManagerTest.this.resultBuilder, this.taskID, "T");
                this.count++;
            }

            @Override
            public void onDestroy() {
                appendWithID(BaseLoopableTaskManagerTest.this.resultBuilder, this.taskID, "D");
            }

            @Override
            public boolean isDone() {
                return this.count >= loops;
            }
        };
    }

    private void appendWithID(final StringBuilder sb, final int id, final String text) {
        sb.append(String.format("%d:%s,", id, text));
    }
}
