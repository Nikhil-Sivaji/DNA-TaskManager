import java.time.LocalDateTime;
import java.util.*;

public class TaskManager implements Scheduler
{

    private LinkedList<Task> tasks;
    private UndoManager undoManager;
    private int nextId;

    public TaskManager()
    {
        this.tasks = new LinkedList<>();
        this.undoManager = new UndoManager();
        this.nextId = 1;

    }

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

    public Task addTask(String title, int priority, LocalDateTime deadline)
    {
        Task task = new Task(nextId, title, priority, deadline);
        nextId++;
        tasks.add(task);
        undoManager.saveAction(new Action("ADD",null, task.copy()));
        return task;
    }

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

    public boolean editTask(int id, String title, int newPriority, LocalDateTime newDeadline)
    {
        Task task = searchTask(id);
        if (task == null) {
            return false;
        }
        Task before = task.copy();
        task.setPriority(newPriority);
        task.setDeadline(newDeadline);
        undoManager.saveAction(new Action("EDIT",before, task.copy()));
        return true;
    }

    public List<Task> getAllTasks()
    {
        return tasks;
    }

    public List<Task> sortByDeadline()
    {
        LinkedList<Task> sortedTasks = new LinkedList<>(this.tasks);
        sortedTasks.sort(Comparator.comparing(Task::getDeadline));
        return sortedTasks;
    }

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
    public List<Task> getMostUrgentTasks() {
        return getUrgentTasks(3);
    }
    public List<Task> sortByPriority()
    {
        LinkedList<Task> sortedTasks = new LinkedList<>(this.tasks);
        sortedTasks.sort(Comparator.comparing(Task::getPriority, Comparator.reverseOrder()).thenComparing(Task::getDeadline));
        return sortedTasks;
    }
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
                tasks.remove(searchTask(action.getAfter().getId()));
                break;
            case "EDIT":
            case "COMPLETE":
                restore(action.getAfter());
                break;
        }
        return true;
    }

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