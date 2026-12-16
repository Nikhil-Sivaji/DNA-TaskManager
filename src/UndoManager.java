import java.util.Stack;

/**
 * Keeps track of undo and redo using two stacks.
 * We used stacks because the last thing you did should be the first thing undone.
 */
public class UndoManager
{
    private Stack<Action> undoStack;//Stack for undoing action
    private Stack<Action> redoStack;//Stack for redoing actions

    /**
     * Starts with both stacks empty.
     */
    public UndoManager()//Declare both empty stacks
    {

        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    /**
     * Saves a new action so it can be undone. Also clears the redo stack.
     * @param a the action that just happened
     */
    public void saveAction(Action a){
        undoStack.push(a);// PLaces new changes onto undo stack
        redoStack.clear();// Cleared from redo stack since old undone changes can't be redone anymore
    }

    /**
     * Takes the last action off the undo stack and moves it to the redo stack.
     * @return the action to undo, or null if there is nothing to undo
     */
    public Action popUndo(){
        if (undoStack.isEmpty()) { return null; }//Since nothing is there, you return none
        Action a = undoStack.pop();
        redoStack.push(a);
        return a;
    }

    /**
     * Takes the last undone action off the redo stack and moves it back to the undo stack.
     * @return the action to redo, or null if there is nothing to redo
     */
    public Action popRedo(){

        if (redoStack.isEmpty()) { return null; }//Since nothing is there, you return none
        Action a = redoStack.pop();
        undoStack.push(a);
        return a;
    }

    /**
     * Checks if there is anything to undo.
     * @return true if the undo stack isn't empty
     */
    public boolean canUndo()
    {
            return !undoStack.isEmpty();//Checks if it is empty
    };
    /**
     * Checks if there is anything to redo.
     * @return true if the redo stack isn't empty
     */
    public boolean canRedo(){
        return !redoStack.isEmpty();//Checks if redoStakc is empty if nto returns true since you can redo
    };
}
