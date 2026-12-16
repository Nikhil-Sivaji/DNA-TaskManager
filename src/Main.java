import java.util.List;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.LocalDateTime;

/**
 * Runs the task scheduler in the console with a menu.
 */
public class Main
{
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    /**
     * Shows the menu over and over until the user exits.
     * @param args not used
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("===== Task Scheduler =====");
            System.out.println("1) Add task");
            System.out.println("2) Edit task");
            System.out.println("3) Remove task");
            System.out.println("4) Complete task");
            System.out.println("5) Search task by id");
            System.out.println("6) Show all tasks");
            System.out.println("7) Sort by deadline");
            System.out.println("8) Sort by priority");
            System.out.println("9) Most urgent tasks");
            System.out.println("10) Overdue tasks");
            System.out.println("11) Undo");
            System.out.println("12) Redo");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            if (!in.hasNextInt()) {
                break;
            }
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1": {
                    System.out.println("Title: ");
                    String title = in.nextLine();
                    int priority = readInt(in, "Priority (1-5, 5 = most important): ");
                    LocalDateTime deadline = readDate(in, "Deadline (yyyy-MM-dd HH:mm): ");
                    Task task = manager.addTask(title, priority, deadline);
                    System.out.println("Added " + task);
                    break;
                }
                case "2": {
                    int id = readInt(in, "Task id: ");
                    System.out.print("New title: ");
                    String title = in.nextLine();
                    int priority = readInt(in, "New priority: ");
                    LocalDateTime deadline = readDate(in, "New deadline (yyyy-MM-dd HH:mm): ");
                    if (manager.editTask(id, title, priority, deadline)) {
                        System.out.println("Task updated.");
                    } else {
                        System.out.println("No task with id " + id);
                    }
                    break;
                }
                case "3": {
                    int id = readInt(in, "Task id: ");
                    System.out.println(manager.removeTask(id) ? "Task removed." : "No task with id " + id);
                    break;
                }
                case "4": {
                    int id = readInt(in, "Task id: ");
                    System.out.println(manager.completeTask(id) ? "Task removed." : "No task with id " + id);
                    break;
                }
                case "5": {
                    int id = readInt(in, "Task id: ");
                    Task task = manager.searchTask(id);
                    System.out.println(task == null ? "No task with id " + id : task.toString());
                    break;
                }
                case "6":
                    List<Task> all = manager.getAllTasks();
                    if (all.isEmpty()) {
                        System.out.println("No tasks yet.");
                    } else {
                        for (Task t : all) {
                            System.out.println(t);
                        }
                    }
                    break;
                case "7":
                    printTasks(manager.sortByDeadline());
                    break;
                case "8":
                    printTasks(manager.sortByPriority());
                    break;
                case "9":
                    printTasks(manager.getMostUrgentTasks());
                    break;
                case "10":
                    printTasks(manager.getOverdueTasks());
                    break;
                case "11":
                    System.out.println(manager.undo() ? "Undone." : "Nothing to undo.");
                    break;
                case "12":
                    System.out.println(manager.redo() ? "Redone." : "Nothing to redo.");
                    break;
                case "0":
                    running = false;
                    System.out.println("Bye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    /**
     * Prints each task on its own line, with (done) next to the finished ones.
     * @param tasks the tasks to print
     */
    public static void printTasks(List<Task> tasks) {
        if(tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        for(Task task : tasks) {
            String status = task.isCompleted() ? " (done)" : "";
            System.out.println(task + status);
        }
    }

    /**
     * Keeps asking until the user types a whole number.
     * @param in the scanner to read from
     * @param prompt the message to show the user
     * @return the number they typed
     */
    private static int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
    /**
     * Keeps asking until the user types a date in the right format.
     * @param in the scanner to read from
     * @param prompt the message to show the user
     * @return the date and time they typed
     */
    private static LocalDateTime readDate(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            try {
                return LocalDateTime.parse(line, FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Use the format yyyy-MM-dd HH:mm, e.g. 2026-12-20 17:00");
            }
        }
    }
}
