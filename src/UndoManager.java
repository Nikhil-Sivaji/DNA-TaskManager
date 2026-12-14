import java.util.Stack;

public class UndoManager
{
    private Stack<Action> undoStack;
    private Stack<Action> redoStack;

    public UndoManager(){
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    public void saveAction(Action a){
        undoStack.push(a);
        redoStack.clear();
    }

    public Action popUndo(){
        if (undoStack.isEmpty()) { return null; }
        Action a = undoStack.pop();
        redoStack.push(a);
        return a;
    }

    public Action popRedo(){
        if (redoStack.isEmpty()) { return null; }
        Action a = redoStack.pop();
        undoStack.push(a);
        return a;
    }

    public boolean canUndo(){return !undoStack.isEmpty();};
    public boolean canRedo(){return !redoStack.isEmpty();};
}
