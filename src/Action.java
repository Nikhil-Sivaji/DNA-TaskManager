/**
 * Stores one change that was made to a task so we can undo or redo it later.
 */
public class Action
{
    private String type;

    private Task before;

    private Task after;

    /**
     * Makes a new action.
     * @param type what kind of change it was (ADD, REMOVE, EDIT or COMPLETE)
     * @param before copy of the task before the change, null if it was just added
     * @param after copy of the task after the change, null if it was removed
     */
    public Action(String type, Task before, Task after) {
        this.type = type;
        this.before = before;
        this.after = after;
    }

    /**
     * Gets the type of action.
     * @return the type, like "ADD" or "EDIT"
     */
    public String getType()
    { return type; }
    /**
     * Gets the task from before the change.
     * @return the old version of the task, or null if there wasn't one
     */
    public Task getBefore()
    { return before; }
    /**
     * Gets the task from after the change.
     * @return the new version of the task, or null if it got removed
     */
    public Task getAfter()
    { return after; }




}
