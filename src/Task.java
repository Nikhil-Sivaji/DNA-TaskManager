import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * One task in the scheduler. Has an id, title, priority, deadline, and if it's done or not.
 */
public class Task
{
    private int id;
    private String title;
    private int priority;
    private LocalDateTime deadline;
    private boolean completed;

    /**
     * Makes a new task. It always starts as not completed.
     * @param id the task's id number
     * @param title name of the task
     * @param priority how important it is, higher number means more important
     * @param deadline when it's due
     */
    public Task(int id, String title, int priority, LocalDateTime deadline)
    {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.deadline = deadline;
        this.completed = false;

    }


    /**
     * Gets the id.
     * @return the task's id
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the title.
     * @return the task's title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets the priority.
     * @return the priority number
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Gets the deadline.
     * @return the date and time it's due
     */
    public LocalDateTime getDeadline() {
        return deadline;
    }

    /**
     * Checks if the task is done.
     * @return true if it's completed
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Changes the title.
     * @param title the new title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Changes the priority.
     * @param priority the new priority
     */
    public void setPriority(int priority) {
        this.priority = priority;
    }

    /**
     * Changes the deadline.
     * @param deadline the new deadline
     */
    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    /**
     * Sets if the task is done or not.
     * @param completed true if it's done
     */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }


    /**
     * Makes a copy of this task. We need this for undo so the saved version
     * doesn't change when the real task does.
     * @return a new task with all the same info
     */
    public Task copy()
    {
        Task task = new Task(id, title, priority, deadline);
        task.completed = this.completed;
        return task;
    }

    /**
     * Checks if the deadline already passed and the task still isn't done.
     * @return true if it's overdue
     */
    public  boolean isOverdue()
    {
        if(this.deadline.isBefore(LocalDateTime.now()) && !this.isCompleted())
        {
            return true;
        }
        return false;
    }
    
    /**
     * Turns the task into a String so we can print it.
     * @return the priority, deadline, title and id in brackets
     */
    @Override
    public String toString()
    {
        return "[" + getId() + "] " + getTitle()
                + " | priority " + getPriority()
                + " | due " + getDeadline().format(java.time.format.DateTimeFormatter.ofPattern("MMM d, h:mm a"))
                + (isCompleted() ? " | done" : "");
    }

}
