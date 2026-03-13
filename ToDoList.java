import java.util.ArrayList;

public class ToDoList {
    String toDoListName;
    ArrayList<Task> toDoLists = new ArrayList<>();

    public ToDoList(String name) {
        this.toDoListName = name;
    }

    public void createTask(String taskName, int taskDate, String taskComment, boolean taskStatus) {
        Task ListTask = new Task(taskName, taskDate, taskComment, taskStatus);
        toDoLists.add(ListTask);
    }

    public String toString() {
        String tasks = "";

        for (Task task : toDoLists) {
            String name = task.getName();
            String date = task.getDate();
            String comment = task.getComment();
            String status = String.valueOf(task.getStatus());

            tasks += name + ":\n  Due: " + date + "\n  Comments: " + comment + "\n  Completed: " + status + "\n";
        }

        return tasks;
    }
}
