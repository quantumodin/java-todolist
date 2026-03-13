public class Task {
    private String taskName;
    private int taskDate;
    private String taskComment;
    private boolean taskStatus;

    public Task(String name, int date, String comment, boolean status) {
        this.taskName = name;
        this.taskDate = date;
        this.taskComment = comment;
        this.taskStatus = status;
    }

    public void editName(String newName) {
        this.taskName = newName;
    }

    public void editDate(int newDate) {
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
        return String.format("%06d", this.taskDate).replaceFirst("(\\d{2})(\\d{2})(\\d{2})", "$1/$2/$3");
    }

    public String getComment() {
        return this.taskComment;
    }

    public boolean getStatus() {
        return this.taskStatus;
    }
}
