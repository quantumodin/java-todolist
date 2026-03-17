import java.util.ArrayList;

public class ToDoList {
    String toDoListName;
    ArrayList<Task> tasksList = new ArrayList<>();

    public ToDoList(String name) {
        this.toDoListName = name;
    }

    public void createTask(String taskName, int[] taskDate, String taskComment, boolean taskStatus) {
        Task ListTask = new Task(taskName, taskDate, taskComment, taskStatus);
        tasksList.add(ListTask);
    }

    public void editTaskName(int task, String newName) {
        tasksList.get(task).editName(newName);
    }

    public void editTaskDate(int task, int[] newDate) {
        tasksList.get(task).editDate(newDate);
    }

    public void editTaskComment(int task, String newComment) {
        tasksList.get(task).editComment(newComment);
    }

    public void editTaskStatus(int task, boolean newStatus) {
        tasksList.get(task).editStatus(newStatus);
    }

    public void deleteTask(int task) {
        tasksList.remove(task);
    }

    public String getListName() {
        return this.toDoListName;
    }

    public Task getTask(int task) {
        return tasksList.get(task);
    }

    public int getTaskCount() {
        return tasksList.size();
    }

    public boolean getTaskStatus(int task) {
        return tasksList.get(task).getStatus();
    }

    public String toString() {
        String tasks = "";
        int taskNumer = 1;

        for (Task task : tasksList) {
            String name = task.getName();
            String date = task.getDate();
            String comment = task.getComment();
            String status = "";
            if (task.getStatus()) {
                status = "Yes";
            } else {
                status = "No";
            }

            tasks +=    String.valueOf(taskNumer) + ") " + 
                        name + ":\n  Due: " + date + "\n  Comments: " + 
                        comment + "\n  Completed: " + 
                        status + "\n";
            taskNumer++;
        }

        return tasks;
    }
}
