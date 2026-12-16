import java.util.Stack;

public class UndoManager
{
    private Stack<Action> undoStack;//Stack for undoing action
    private Stack<Action> redoStack;//Stack for redoing actions

    public UndoManager()//Declare both empty stacks
    {

        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    public void saveAction(Action a){
        undoStack.push(a);// PLaces new changes onto undo stack
        redoStack.clear();// Cleared from redo stack since old undone changes can't be redone anymore
    }

    public Action popUndo(){
        if (undoStack.isEmpty()) { return null; }//Since nothing is there, you return none
        Action a = undoStack.pop();
        redoStack.push(a);
        return a;
    }

    public Action popRedo(){

        if (redoStack.isEmpty()) { return null; }//Since nothing is there, you return none
        Action a = redoStack.pop();
        undoStack.push(a);
        return a;
    }

    public boolean canUndo()
    {
            return !undoStack.isEmpty();//Checks if it is empty
    };
    public boolean canRedo(){
        return !redoStack.isEmpty();//Checks if redoStakc is empty if nto returns true since you can redo
    };
}
