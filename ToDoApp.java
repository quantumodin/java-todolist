import java.util.Scanner;
import java.util.ArrayList;

public class ToDoApp {
    static ArrayList<ToDoList> ToDoLists = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        clearScreen();
        displayWelcome();
        displayMenu();

        while (true) {
            System.out.print("Enter a number (0 to quit, 5 to show options): ");

            if (scanner.hasNextInt()) {
                int option = Integer.valueOf(scanner.nextLine());
                if (option == 0) {
                    break;
                } else if (option == 5) {
                    clearScreen();
                    displayMenu();
                } else if (option == 1) {
                    displayLists();
                } else if (option == 2) {
                    createList();
                } else if (option == 3) {
                    if (ToDoLists.size() > 0) {
                        listManager();
                    } else {
                        System.out.println("There are no lists to manage");
                    }
                } else if (option == 4) {
                    if (ToDoLists.size() > 0) {
                        deleteList();
                    } else {
                        System.out.println("There are no lists to delete");
                    }
                } else {
                    System.out.println("Invalid option");
                }
            } else {
                System.out.println("That's not a number");
                scanner.nextLine();
            }
        }
    }

    private static void displayWelcome() {
        System.out.println("-----------------");
        System.out.println("| TaskMaster 67 |");
        System.out.println("-----------------");
        System.out.println("By Quantum Odin");
        System.out.println("");
    }

    private static void displayMenu() {
        System.out.println("1. view lists");
        System.out.println("2. create list");
        System.out.println("3. manage list");
        System.out.println("4. delete list");
    }

    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void displayLists() {
        System.out.println("ToDo Lists:");
        for (int i = 0; i < ToDoLists.size(); i++) {
            System.out.println((i + 1) + ". " + ToDoLists.get(i).getListName());
        }
        System.out.println("");
    }

    private static void createList() {
        while (true) {
            System.out.print("List name (leave empty to cancel): ");
            String input = scanner.nextLine();

            if (input.equals("")) {
                break;
            } else {
                ToDoList ToDoListInstance = new ToDoList(input);
                ToDoLists.add(ToDoListInstance);
                System.out.println("Created new list");
                break;
            }
        }
    }

    private static void deleteList() {
        displayLists();

        while (true) {
            System.out.print("Which list would you like to delete? Enter a number (0 to cancel): ");
            if (scanner.hasNextInt()) {
                int input = Integer.valueOf(scanner.nextLine());

                if (input == 0) {
                    break;
                }

                if (input > ToDoLists.size()) {
                    System.out.println("Number is out of range");
                } else {
                    ToDoLists.remove(input - 1);
                    System.out.println("Removed list");
                    break;
                }
            } else {
                System.out.println("That's not a number");
                scanner.nextLine();
            }
        }
    }

    private static void listManager() {
        clearScreen();
        displayLists();

        while (true) {
            System.out.print("Enter a number to select a list (0 to cancel): ");
            if (scanner.hasNextInt()) {
                int input = Integer.valueOf(scanner.nextLine());

                if (input == 0) {
                    break;
                }

                if (input > ToDoLists.size()) {
                    System.out.println("Number is out of range");
                } else {
                    taskManager(ToDoLists.get(input - 1));
                    break;
                }
            } else {
                System.out.println("That's not a number");
                scanner.nextLine();
            }
        }
    }

    private static void taskManager(ToDoList selectedList) {
        while (true) {
            clearScreen();
            System.out.println(selectedList.getListName() + ":");
            System.out.println(selectedList);
            System.out.println("");
            System.out.println("1. add task");
            System.out.println("2. edit task");
            System.out.println("3. delete task");
            System.out.println("4. toggle completion status");
            System.out.println("5. remove completed");
            System.out.print("Enter a number (0 to exit): ");

            if (scanner.hasNextInt()) {
                int input = Integer.valueOf(scanner.nextLine());
                if (input == 0) {
                    break;
                }

                if (input == 1) {
                    addTask(selectedList);
                } else if (input == 2) {
                    if (selectedList.getTaskCount() > 0) {
                        editTask(selectedList);
                    }
                } else if (input == 3) {
                    if (selectedList.getTaskCount() > 0) {
                        deleteTask(selectedList);
                    }
                } else if (input == 4) {
                    if (selectedList.getTaskCount() > 0) {
                        toggleTaskCompletion(selectedList);
                    }
                } else if (input == 5) {
                    if (selectedList.getTaskCount() > 0) {
                        deleteCompletedTasks(selectedList);
                    }
                } else {
                    System.out.println("Invalid option");
                }
            } else {
                System.out.println("That's not a number");
                scanner.nextLine();
            }
        }
    }

    private static void addTask(ToDoList selectedList) {
        // task name
        System.out.print("Task name (leave empty to cancel): ");
        String taskName = scanner.nextLine();

        if (taskName.equals("")) {
            return;
        }

        // task due date
        int[] taskDueDate = promptDueDate();

        // task comment
        System.out.print("Comments (leave empty to skip): ");
        String taskComment = scanner.nextLine();

        selectedList.createTask(taskName, taskDueDate, taskComment, false);
    }

    private static void editTask(ToDoList selectedList) {
        // select task
        int taskSelection = 0;

        while (true) {
            System.out.print("Select task (0 to cancel): ");
            if (scanner.hasNextInt()) {
                int input = Integer.valueOf(scanner.nextLine());

                if (input == 0) {
                    return;
                }
                
                if (input > selectedList.getTaskCount()) {
                    System.out.println("Number is out of range");
                } else {
                    taskSelection = input - 1;
                    break;
                }
            } else {
                System.out.println("That's not a number");
                scanner.nextLine();
            }
        }

        Task selectedTask = selectedList.getTask(taskSelection);

        // select action
        clearScreen();
        System.out.println(selectedTask);
        System.out.println("What would you like to edit?");
        System.out.println("1. name");
        System.out.println("2. due date");
        System.out.println("3. comment");
        
        while (true) {
            System.out.print("Enter a number (0 to cancel): ");
            if (scanner.hasNextInt()) {
                int action = Integer.valueOf(scanner.nextLine());

                if (action == 0) {
                    return;
                }

                if (action == 1) {
                    System.out.print("Task name: ");
                    String taskName = scanner.nextLine();
                    selectedTask.editName(taskName);
                    return;
                } else if (action == 2) {
                    int[] taskDueDate = promptDueDate();
                    selectedTask.editDate(taskDueDate);
                    return;
                } else if (action == 3) {
                    System.out.print("Comments: ");
                    String taskComments = scanner.nextLine();
                    selectedTask.editComment(taskComments);
                    return;
                } else {
                    System.out.println("Invalid option");
                }
            } else {
                System.out.println("That's not a number");
                scanner.nextLine();
            }
        }
        
    }

    private static int[] promptDueDate() {
        int[] taskDueDate = new int[3];

        while (true) {
            System.out.print("Due date (MM/DD/YY): ");
            String dateInput = scanner.nextLine();

            if (dateInput.length() == 8) {
                int firstSlash = dateInput.indexOf("/");
                if (firstSlash != -1 && dateInput.indexOf('/', firstSlash + 1) != -1) {
                    String[] taskDueDateParts = dateInput.split("/");
                    for (int i = 0; i < taskDueDateParts.length; i++) {
                        taskDueDate[i] = Integer.valueOf(taskDueDateParts[i]);
                    }

                    if (taskDueDate[0] > 12) {
                        System.out.println("Month out of range");
                    } else if (taskDueDate[1] > 31) {
                        System.out.println("Day out of range");
                    } else {
                        break;
                    }
                }
            } else {
                System.out.println("Incorrect format");
            }
        }

        return taskDueDate;
    }

    private static void deleteTask(ToDoList selectedList) {
        while (true) {
            System.out.print("Which task would you like to delete? (0 to cancel): ");
            if (scanner.hasNextInt()) {
                int input = Integer.valueOf(scanner.nextLine());

                if (input == 0) {
                    return;
                }

                if ((input - 1) > selectedList.getTaskCount()) {
                    System.out.println("Number is out of range");
                } else {
                    selectedList.deleteTask(input - 1);
                    break;
                }
            } else {
                System.out.println("That's not a number");
                scanner.nextLine();
            }
        }        
    }

    private static void toggleTaskCompletion(ToDoList selectedList) {
        while (true) {
            System.out.print("Enter task to toggle completion (0 to cancel): ");

            if (scanner.hasNextInt()) {
                int input = Integer.valueOf(scanner.nextLine());

                if (input == 0) {
                    return;
                }

                if ((input - 1) > selectedList.getTaskCount()) {
                    System.out.println("Number is out of range");
                } else {
                    boolean newStatus = true;
                    if (selectedList.getTaskStatus(input - 1)) {
                        newStatus = false;
                    }
                    selectedList.editTaskStatus((input - 1), newStatus);
                    break;
                }
            } else {
                System.out.println("That's not a number");
                scanner.nextLine();
            }
        }
    }

    private static void deleteCompletedTasks(ToDoList selectedList) {
        while (true) {
            if (!containsCompletedTasks(selectedList)) {
                return;
            }

            for (int i = 0; i < selectedList.getTaskCount(); i++) {
                if (selectedList.getTask(i).getStatus()) {
                    selectedList.deleteTask(i);
                }
            }
        }
    }

    private static boolean containsCompletedTasks(ToDoList selectedList) {
        for (Task listTask : selectedList.tasksList) {
            if (listTask.getStatus()) {
                return true;
            }
        }

        return false;
    }
}