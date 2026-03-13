import java.util.Scanner;
import java.util.ArrayList;

public class ToDoApp {
    public static void main(String[] args) {
        ToDoList FirstToDoList = new ToDoList("My ToDo List");
        FirstToDoList.createTask("Watch anime", 31326, "Dr. Stone", false);
        FirstToDoList.createTask("Play fate/stay night", 31426, "", false);

        System.out.println(FirstToDoList);
    }
}
