public class Task {
    private String taskName;
    private int[] taskDate = new int[3];
    private String taskComment;
    private boolean taskStatus;

    public Task(String name, int[] date, String comment, boolean status) {
        this.taskName = name;
        this.taskDate = date;
        this.taskComment = comment;
        this.taskStatus = status;
    }

    public void editName(String newName) {
        this.taskName = newName;
    }

    public void editDate(int[] newDate) {
        this.taskDate = newDate;
    }

    public void editComment(String newComment) {
        this.taskComment = newComment;
    }

    public void editStatus(boolean newStatus) {
        this.taskStatus = newStatus;
    }

    public String getName() {
        return this.taskName;
    }

    public String getDate() {
        String month = String.format("%02d", this.taskDate[0]);
        String day   = String.format("%02d", this.taskDate[1]);
        String year  = String.format("%02d", this.taskDate[2]);
        return month + "/" + day + "/" + year;
    }

    public String getComment() {
        return this.taskComment;
    }

    public boolean getStatus() {
        return this.taskStatus;
    }

    public String toString() {
        String name = this.taskName;
        String date = getDate();
        String comment = this.taskComment;
        String status = "";
        if (this.taskStatus) {
            status = "Yes";
        } else {
            status = "No";
        }

        return  "Task: " + name + "\n" + 
                "Due date: " + date + "\n" +
                "Comments: " + comment + "\n" +
                "Completed: " + status + "\n";
    }
}
