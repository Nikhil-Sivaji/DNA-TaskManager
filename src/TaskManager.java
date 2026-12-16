import java.time.LocalDateTime;
import java.util.*;


/**
 * Does the main work of the scheduler. Keeps the tasks in a LinkedList
 * and uses UndoManager for undo and redo.
 */
public class TaskManager implements Scheduler
{

    private LinkedList<Task> tasks;
    private UndoManager undoManager;
    private int nextId;

    /**
     * Starts with no tasks. The first id is 1.
     */
    public TaskManager()
    {
        this.tasks = new LinkedList<>();
        this.undoManager = new UndoManager();
        this.nextId = 1;

    }

    /**
     * Searches for a task with the given ID by going through the list one by one.
     * @param id the id to look for
     * @return the task with that id, or null if it's not in the list
     */
    public Task searchTask(int id)
    {
        Task task = null;
        for (Task t : this.tasks) {
            if (t.getId() == id) {
                task = t;
                return task;
            }
        }

        return task;
    }

    /**
     * Makes a new task, gives it the next id, and adds it to the list.
     * @param title name of the task
     * @param priority how important it is, higher is more important
     * @param deadline when it's due
     * @return the new task
     */
    public Task addTask(String title, int priority, LocalDateTime deadline)
    {
        Task task = new Task(nextId, title, priority, deadline);
        nextId++;
        tasks.add(task);
        undoManager.saveAction(new Action("ADD",null, task.copy()));
        return task;
    }

    /**
     * Removes a task from the list and saves it so it can be undone.
     * @param id id of the task to remove
     * @return true if it was removed, false if the id wasn't found
     */
    public boolean removeTask(int id)
    {
        Task task = searchTask(id);
        if (task == null) {
            return false;
        }
        tasks.remove(task);
        undoManager.saveAction(new Action("REMOVE",task.copy(), null));
        return true;
    }

    /**
     * Edits a task and saves the old version so it can be undone.
     * @param id id of the task to edit
     * @param title the new title
     * @param newPriority the new priority
     * @param newDeadline the new deadline
     * @return true if it was edited, false if the id wasn't found
     */
    public boolean editTask(int id, String title, int newPriority, LocalDateTime newDeadline)
    {
        Task task = searchTask(id);
        if (task == null) {
            return false;
        }
        Task before = task.copy();
        task.setTitle(title);
        task.setPriority(newPriority);
        task.setDeadline(newDeadline);
        undoManager.saveAction(new Action("EDIT",before, task.copy()));
        return true;
    }

    /**
     * Gets all the tasks.
     * @return the list of tasks in the order they're stored
     */
    public List<Task> getAllTasks()
    {
        return tasks;
    }

    /**
     * Sorts a copy of the list by deadline, so the original order stays the same.
     * @return new list with the earliest deadline first
     */
    public List<Task> sortByDeadline()
    {
        LinkedList<Task> sortedTasks = new LinkedList<>(this.tasks);
        sortedTasks.sort(Comparator.comparing(Task::getDeadline));
        return sortedTasks;
    }

    /**
     * Uses a PriorityQueue to find the most urgent tasks that aren't done yet.
     * Earliest deadline goes first, and if there's a tie the higher priority wins.
     * @param n the max number of tasks to get
     * @return list of up to n tasks, most urgent first
     */
    public List<Task> getUrgentTasks(int n)
    {
        PriorityQueue<Task> urgentTasks = new PriorityQueue<>(Comparator.comparing(Task::getDeadline).thenComparing(Task::getPriority, Comparator.reverseOrder()));
        for(Task task : tasks)
        {
            if(!task.isCompleted())
            {
                urgentTasks.add(task);
            }
        }

        ArrayList<Task> result = new ArrayList<>();

        while(!urgentTasks.isEmpty() && result.size() < n)
        {
            result.add(urgentTasks.poll());
        }
        return result;

    }

    /**
     * Marks a task as done and saves it so it can be undone.
     * @param id id of the task that's done
     * @return true if it worked, false if the id wasn't found
     */
    public boolean completeTask(int id)
    {
        Task task = searchTask(id);
        if (task == null) {
            return false;
        }
        Task before = task.copy();
        task.setCompleted(true);
        undoManager.saveAction(new Action("COMPLETE",before,task.copy()));
        return true;
    }


    //Remaining Methods
    /**
     * Gets the top 3 most urgent tasks.
     * @return list of up to 3 tasks
     */
    public List<Task> getMostUrgentTasks() {
        return getUrgentTasks(3);
    }
    /**
     * Sorts a copy of the list by priority. If two are the same, the earlier deadline goes first.
     * @return new list with the highest priority first
     */
    public List<Task> sortByPriority()
    {
        LinkedList<Task> sortedTasks = new LinkedList<>(this.tasks);
        sortedTasks.sort(Comparator.comparing(Task::getPriority, Comparator.reverseOrder()).thenComparing(Task::getDeadline));
        return sortedTasks;
    }
    /**
     * Goes through the list and finds every task that's overdue.
     * @return list of the overdue tasks
     */
    public List<Task> getOverdueTasks()
    {
        List<Task> overdue = new ArrayList<>();
        for(Task task : tasks) {
            if(task.isOverdue())
            {
                overdue.add(task);
            }
        }
        return overdue;
    }

    /**
     * Undoes the last add, remove, edit or complete.
     * @return true if it undid something, false if there was nothing to undo
     */
    public boolean undo()
    {
        Action action = undoManager.popUndo();
        if (action == null) {
            return false;
        }
        switch (action.getType()) {
            case "ADD":
                tasks.remove(searchTask(action.getAfter().getId()));
                break;
            case "REMOVE":
                tasks.add(action.getBefore());
                break;
            case "EDIT":
            case "COMPLETE":
                restore(action.getBefore());
                break;
        }
        return true;
    }

    /**
     * Does the last undone action again.
     * @return true if it redid something, false if there was nothing to redo
     */
    public boolean redo()
    {
        Action action = undoManager.popRedo();
        if (action == null) {
            return false;
        }
        switch (action.getType()) {
            case "ADD":
                tasks.add(action.getAfter().copy());
                break;
            case "REMOVE":
                tasks.remove(searchTask(action.getBefore().getId()));
                break;
            case "EDIT":
            case "COMPLETE":
                restore(action.getAfter());
                break;
        }
        return true;
    }

    /**
     * Helper for undo and redo. Puts the saved info back into the real task.
     * @param snapshot the saved copy of the task
     */
    private void restore(Task snapshot) {
        Task task = searchTask(snapshot.getId());
        if(task != null) {
            task.setTitle(snapshot.getTitle());
            task.setPriority(snapshot.getPriority());
            task.setDeadline(snapshot.getDeadline());
            task.setCompleted(snapshot.isCompleted());
        }
    }







}


//public class TaskManager {
//    public Scanner s = new Scanner(System.in);
//    int capacity;
//    ArrayList<Task> tasks;
//    public TaskManager(int capacity)
//    {
//        this.capacity = capacity;
//    }
//    // add
//    public void enqueue(Task task) {
//        tasks.add(task);
//        System.out.println("Task inserted");
//    }
//
//    // delete
//    public void dequeue(Task task) {
//        tasks.remove(task);
//        System.out.println("Task deleted");
//    }
//
//}
//
//void main() {
//    while (true) {
//        System.out.print("1.) add Task\n2.) edit Task\n3.) remove Task\n4) exit");
//        int choice = s.nextInt();
//        switch(choice) {
//            case 1:
//                System.out.println("Enter task name");
//                String title = new Scanner(System.in).next();
//                System.out.println("Enter task description");
//                String description = new Scanner(System.in).next();
//        }
//    }
//}