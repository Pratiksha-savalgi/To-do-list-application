import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n--- TO DO LIST ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Remove Task");
            System.out.println("4. Mark Completed");
            System.out.println("5. Search Task by ID");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch(choice){

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Priority: ");
                    int priority = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Due Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    Task t = new Task(id, title, priority, date);
                    System.out.println(manager.add(t));
                    break;

                case 2:
                    manager.view();
                    break;

                case 3:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    System.out.println(manager.remove(removeId));
                    break;

                case 4:
                    System.out.print("Enter ID to mark completed: ");
                    int compId = sc.nextInt();
                    System.out.println(manager.markCompleted(compId));
                    break;

                case 5:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    String result = manager.searchId(searchId);
                    System.out.println(result);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}