import java.util.Stack;

public class UndoManager
{
    private Stack<Action> undoStack;
    private Stack<Action> redoStack;

    public UndoManager(){}
    public void saveAction(Action a){};
    public Action popUndo(){return null;}
    public Action popRedo(){return null;}
    public boolean canUndo(){return false;};
    public boolean canRedo(){return false;};

}
