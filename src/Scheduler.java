import java.time.LocalDateTime;
import java.util.List;

/**
 * Lists all the methods a task scheduler needs to have.
 */
public interface Scheduler
{
    /**
     * Adds a new task.
     * @param title name of the task
     * @param priority how important it is
     * @param deadline when it's due
     * @return the task that was added
     */
    Task addTask(String title, int priority, LocalDateTime deadline);
    /**
     * Removes a task.
     * @param id id of the task to remove
     * @return true if it was removed, false if the id wasn't found
     */
    boolean removeTask(int id);

    /**
     * Edits a task that already exists.
     * @param id id of the task to edit
     * @param newTitle the new title
     * @param newPriority the new priority
     * @param newDeadline the new deadline
     * @return true if it worked, false if the id wasn't found
     */
    boolean editTask(int id, String newTitle, int newPriority, LocalDateTime newDeadline);

    /**
     * Marks a task as done.
     * @param id id of the task
     * @return true if it worked, false if the id wasn't found
     */
    boolean completeTask(int id);
    /**
     * Finds a task by its id.
     * @param id the id to look for
     * @return the task, or null if it's not there
     */
    Task searchTask(int id);

    /**
     * Gets every task.
     * @return list of all the tasks
     */
    List<Task> getAllTasks();
    /**
     * Sorts the tasks by deadline.
     * @return list with the earliest deadline first
     */
    List<Task> sortByDeadline();
    /**
     * Sorts the tasks by priority.
     * @return list with the highest priority first
     */
    List<Task> sortByPriority();
    /**
     * Gets the tasks that should be done first.
     * @return list of the most urgent tasks
     */
    List<Task> getMostUrgentTasks();
    /**
     * Gets the tasks that are past their deadline and not done.
     * @return list of overdue tasks
     */
    List<Task> getOverdueTasks();
    /**
     * Undoes the last change.
     * @return true if something was undone, false if there was nothing to undo
     */
    boolean undo();
    /**
     * Redoes the last thing that was undone.
     * @return true if something was redone, false if there was nothing to redo
     */
    boolean redo();
}
