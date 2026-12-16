import javax.swing.*;
import java.awt.*;

/**
 * A simple window for the task manager. It's experimental and isn't connected to TaskManager yet.
 */
public class TaskManagerGUI extends JFrame {

    private final DefaultListModel<String> listModel = new DefaultListModel<>();// Data behind on screen list
    private final JList<String> listTask = new JList<>(listModel);// The task list on the gui
    private final JTextField jTextField = new JTextField(20);// The field where we type our name
    private final JSpinner jSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));// Basically creates the drop down  which allows you to click the priority of the task

    /**
     * Sets up the window with the text box, buttons, pictures and task list.
     */
    public TaskManagerGUI() {
        super("DNA Task Manager");
        setDefaultCloseOperation(EXIT_ON_CLOSE);// Makes program stop when u exit
        setLayout(new BorderLayout(8, 8)); // Sets the windo size

        // The top row
        JPanel input = new JPanel(new FlowLayout(FlowLayout.LEFT));// It is the input panel where you add task
        input.add(new JLabel("Task:"));// The label for the task
        input.add(jTextField);
        input.add(new JLabel("Priority:"));// Label fo rthe priotiy
        input.add(jSpinner);
        JButton addBtn = new JButton("Add");// Add button
        input.add(addBtn);


        // The Header
        JPanel header = new JPanel(new BorderLayout(8, 0));// This is the header with the images :)))
        header.add(input, BorderLayout.CENTER);

        ImageIcon leftLogo = new ImageIcon("src/arjun.png");//My pic
        ImageIcon appLogo = new ImageIcon("src/logo.png");
        ImageIcon rightLogo = new ImageIcon("src/dhruv.png");//Dhruv's pic
        System.out.println("Left: " + leftLogo.getIconWidth() + "  Right: " + rightLogo.getIconWidth());

        if (leftLogo.getIconWidth() > 0)  // If the width basically exists
        {

            setIconImage(appLogo.getImage());
            try { Taskbar.getTaskbar().setIconImage(appLogo.getImage()); }
            catch (Exception ignored) {}
            Image small = leftLogo.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH);
            header.add(new JLabel(new ImageIcon(small)), BorderLayout.WEST);
        }

        if (rightLogo.getIconWidth() > 0) // If this basically exists
        {

            Image small = rightLogo.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH);
            header.add(new JLabel(new ImageIcon(small)), BorderLayout.EAST);
        }

        add(header, BorderLayout.NORTH); // Add the ehader

        // Basically centering the task list
        listTask.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);// Centers the task list
        add(new JScrollPane(listTask), BorderLayout.CENTER);

        // It is the bottom of the action
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // Actions is basiclaly all the buttons e have in this panel, this is the footer seciton
        JButton rmvBtn = new JButton("Remove"); //Remove Button
        JButton undoBtn = new JButton("Undo");//Undo Button
        actions.add(rmvBtn);
        actions.add(undoBtn);
        add(actions, BorderLayout.SOUTH);

        // Adding the button
        addBtn.addActionListener(e -> addTask()); //Event listenr fro the add button
        jTextField.addActionListener(e -> addTask()); // Enter key adds too
        rmvBtn.addActionListener(e -> removeTask());// Event lsiter for the remove bnutton
        undoBtn.addActionListener(e -> undo());// Event listener for the undo button

        //Setting the size of the panel
        setSize(520, 400);
        setLocationRelativeTo(null);
    }

    //The visiula for siplaying the task
    /**
     * Adds what the user typed to the list on screen. Shows a message if the name is empty.
     */
    private void addTask() {
        String name = jTextField.getText().trim();//Name of the task is added on it(Note: external to back end we developed)
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a task name.");
            return;
        }
        int priority = (int) jSpinner.getValue();
        listModel.addElement("[" + priority + "] " + name); // remove once refreshList() is wired up
        jTextField.setText("");
        refreshList();
    }



    /**
     * Removes the selected task from the screen. Shows a message if nothing is selected.
     */
    private void removeTask() {
        int i = listTask.getSelectedIndex();
        if (i < 0) {
            JOptionPane.showMessageDialog(this, "Select a task first.");
            return;
        }
        listModel.remove(i); // remove once refreshList() is wired up
        refreshList();
    }

    /**
     * Runs when you click Undo. Doesn't really undo anything yet since the backend isn't connected.
     */
    private void undo() { //Refresh list is empty, this requires back end and due to time contraint we wont be linkng the two
        refreshList();
    }

    /**
     * Supposed to update the list from the backend, but it's empty for now.
     */
    private void refreshList() {
    }

    /**
     * Opens the window.
     * @param args not used
     */
    public static void main(String[] args)
    {

        SwingUtilities.invokeLater(() -> new TaskManagerGUI().setVisible(true));//Creates my windo and shows it on the screen
    }
}
