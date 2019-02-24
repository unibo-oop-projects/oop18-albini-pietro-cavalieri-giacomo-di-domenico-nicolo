package todo.entities.tasks;

import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

public class QueuedLoopableTaskTest {

    private LoopableTask countUp;
    private LoopableTask countDown;
    private SequentialLoopableTaskManager manager;
    private List<Integer> numbers;

    @Before
    public void createTasks() {
        this.numbers = new ArrayList<>();
        this.manager = new QueuedLoopableTaskManager();
        this.countUp = addToListTask(this.numbers, 0, 10, 1);
        this.countDown = addToListTask(this.numbers, 20, 10, -2);
    }

    @Test
    public void testInsertion() {
        this.manager.add(this.countUp);
        this.manager.add(this.countDown);
        assertTrue(this.manager.getTasksCount() == 2);
    }

    @Test
    public void testDeletion() {
        this.manager.add(this.countUp);
        this.manager.add(this.countDown);
        this.manager.remove(this.countUp);
        assertTrue(this.manager.getTasksCount() == 1);
        this.manager.removeAll();
        assertTrue(this.manager.getTasksCount() == 0);
    }

    @Test
    public void testSingleTaskTick() {
        this.manager.add(this.countUp);
        // Simulate 100 ticks
        for (int i = 0; i < 100; i++) {
            this.manager.tick(1 / 60d); // Delta time is not used here
        }
        assertTrue(this.numbers.equals(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9)));
        // The task should be now deleted
        assertTrue(this.manager.getTasksCount() == 0);
    }

    @Test
    public void testMultipleTaskTick() {
        this.manager.add(this.countUp);
        this.manager.add(this.countDown);
        // Simulate 100 ticks
        for (int i = 0; i < 100; i++) {
            this.manager.tick(1 / 60d); // Delta time is not used here
        }
        assertTrue(this.numbers.equals(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 20, 18, 16, 14, 12)));
        // The tasks should be now deleted
        assertTrue(this.manager.getTasksCount() == 0);
    }

    @Test
    public void testSwitchToTask() {
        this.manager.add(this.countUp);
        // Simulate 100 ticks
        for (int i = 0; i < 100; i++) {
            this.manager.tick(1 / 60d); // Delta time is not used here
            if (i == 5) {
                // At 5th tick, switch to another task
                this.manager.switchToTask(this.countDown);
            }
        }
        assertTrue(this.numbers.equals(Arrays.asList(0, 1, 2, 3, 4, 5, 20, 18, 16, 14, 12)));
        // The tasks should be now deleted
        assertTrue(this.manager.getTasksCount() == 0);
    }

    @Test
    public void testAbortTaskWithAnotherQueuedUp() {
        this.manager.add(this.countUp);
        this.manager.add(this.countDown);
        // Simulate 100 ticks
        for (int i = 0; i < 100; i++) {
            this.manager.tick(1 / 60d); // Delta time is not used here
            if (i == 5) {
                // At 5th tick, abort this task
                this.manager.abortCurrentTask();
            }
        }
        assertTrue(this.numbers.equals(Arrays.asList(0, 1, 2, 3, 4, 5, 20, 18, 16, 14, 12)));
        // The tasks should be now deleted
        assertTrue(this.manager.getTasksCount() == 0);
    }

    @Test
    public void testAbortTaskWithEmptyQueue() {
        this.manager.add(this.countUp);
        // Simulate 100 ticks
        for (int i = 0; i < 100; i++) {
            this.manager.tick(1 / 60d); // Delta time is not used here
            if (i == 5) {
                // At 5th tick, abort this task
                this.manager.abortCurrentTask();
            }
        }
        assertTrue(this.numbers.equals(Arrays.asList(0, 1, 2, 3, 4, 5)));
        // The tasks should be now deleted
        assertTrue(this.manager.getTasksCount() == 0);
    }

    private LoopableTask addToListTask(final List<Integer> list, final int from, final int to, final int delta) {
        if (delta == 0) {
            throw new IllegalArgumentException("Delta can't be 0");
        }
        if (from == to) {
            throw new IllegalArgumentException("From-to range can't be 0");
        }

        return new LoopableTask() {
            private int count = from;

            @Override
            public void onInit() {
            }

            @Override
            public void onTick(final double deltaTime) {
                list.add(this.count);
                this.count += delta;
            }

            @Override
            public void onDestroy() {
            }

            @Override
            public boolean isDone() {
                return to > from ? this.count >= to : this.count <= to;
            }
        };
    }
}
