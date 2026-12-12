import java.time.LocalDateTime;
import java.util.List;

public interface Scheduler
{
    Task addTask(String title, int priority, LocalDateTime deadline);
    boolean removeTask(int id);

    boolean editTask(int id, String newTitle, int newPriority, LocalDateTime newDeadline);

    boolean completeTask(int id);
    Task searchTask(int id);

    List<Task> getAllTasks();
    List<Task> sortByDeadline();
    List<Task> sortByPriority();
    List<Task> getMostUrgentTasks();
    List<Task> getOverdueTasks();
    boolean undo();
    boolean redo();
}
