import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task
{
     private int id;
    private String title;
    private int priority;
    private LocalDateTime deadline;
    private boolean completed;

    public Task(int id, String title, int priority, LocalDateTime deadline)
    {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.deadline = deadline;
        this.completed = false;

    }


    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }


    public Task copy()
    {
        Task task = new Task(id, title, priority, deadline);
        task.completed = this.completed;
        return task;
    }

    public  boolean isOverdue()
    {
        if(this.deadline.isBefore(LocalDateTime.now()) && !this.isCompleted())
        {
            return true;
        }
        return false;
    }
    
    @Override
    public String toString()
    {
        return "[" + getPriority() + " " + getDeadline().toString() + " " + getTitle() + " id: " + getId() + "]";
    }

}
