public class Action
{
    private String type;

    private Task before;

    private Task after;

    public Action(String type, Task before, Task after) {
        this.type = type;
        this.before = before;
        this.after = after;
    }

    public String getType()
    { return type; }
    public Task getBefore()
    { return before; }
    public Task getAfter()
    { return after; }




}
