
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void shouldAddTaskSuccessfully() {
        TaskManager manager = new TaskManager();

        manager.addTask("Learn Gradle");

        assertEquals(1, manager.getTaskCount());
        assertEquals("Learn Gradle", manager.getTasks().get(0));
    }

    @Test
    void newTaskShouldBePending() {
        TaskManager manager = new TaskManager();

        manager.addTask("Build Java Application");

        assertFalse(manager.isCompleted(0));
    }

    @Test
    void shouldMarkTaskAsCompleted() {
        TaskManager manager = new TaskManager();

        manager.addTask("Complete CodeAlpha Task 3");
        manager.completeTask(0);

        assertTrue(manager.isCompleted(0));
    }

    @Test
    void shouldRejectEmptyTask() {
        TaskManager manager = new TaskManager();

        assertThrows(
            IllegalArgumentException.class,
            () -> manager.addTask("")
        );
    }
}

