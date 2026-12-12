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
        return task;
    }

    public boolean removeTask(int id)
    {
        return tasks.remove(searchTask(id));
    }

    public boolean editTask(int id, String title, int newPriority, LocalDateTime newDeadline)
    {
        if(searchTask(id) == null) {
            return false;
        }
        searchTask(id).setTitle(title);
        searchTask(id).setPriority(newPriority);
        searchTask(id).setDeadline(newDeadline);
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

        ArrayList<Task> result = new ArrayList<>(urgentTasks);

        while(result.size() < n)
        {
            result.add(urgentTasks.poll());
        }
        return result;

    }

    public boolean completeTask(int id)
    {
        if(searchTask(id) == null)
        {
            return false;
        }

        searchTask(id).setCompleted(true);
        return true;


    }


    //Remaining Methods
    public List<Task> sortByPriority(){ return null;}

    public List<Task> getOverdueTasks(){ return null;}

    public boolean undo(){ return false; }

    public boolean redo(){ return false;}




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