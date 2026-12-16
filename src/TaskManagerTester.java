import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class TaskManagerTester
{

    LocalDateTime today = LocalDateTime.now();
    //Linked List
    @Test
    void testAddTask()
    {
        TaskManager tm = new TaskManager();
        tm.addTask("Homework", 2, today);
        assertEquals( 1, tm.getAllTasks().size() ); //J Unit Tool which checks if 2 vlaues match and if they do the test passes
    }

    //Removing a task
    @Test
    void testRemoveTask()
    {
        TaskManager tm = new TaskManager();
        Task t = tm.addTask("Essay", 1, today);
        tm.removeTask(t.getId());
        assertEquals(0, tm.getAllTasks().size());
    }


    //Edge Case: Removing an id(Doesn't Exist)
    @Test
    void testRemoveMissingTask()
    {
        TaskManager tm = new TaskManager();
        assertFalse(tm.removeTask(99));
    }

    //Stack: Undo brings back a deleted task
    @Test
    void testUndo()
    {
        TaskManager tm = new TaskManager();
        Task t = tm.addTask("Lab", 2, today);
        tm.removeTask(t.getId());
        tm.undo();
        assertNotNull(tm.searchTask(t.getId()));    // task is back, What is asset not null

    }

    //Stack: redo Deleted is again

    @Test
    void testRedo()
    {
        TaskManager tm = new TaskManager();
        Task t = tm.addTask("Lab", 2, today);
        tm.removeTask(t.getId());
        tm.undo();
        tm.redo();
        assertNull(tm.searchTask(t.getId())); // The task is gone again
    }

    //Edge Case: Undo with nothing to undo
    @Test
    void testUrgentTasks()
    {
        TaskManager tm = new TaskManager();
        tm.addTask("Later", 1, today.plusDays(5));
        tm.addTask("Soon", 1, today.plusDays(1));
        assertEquals("Soon", tm.getUrgentTasks(1).get(0).getTitle());

    }






}
