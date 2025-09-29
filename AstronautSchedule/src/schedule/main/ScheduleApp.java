package schedule.main;
import schedule.factory.TaskFactory;
import schedule.manager.ScheduleManager;
import schedule.model.Task;
import schedule.observer.ConflictObserver;
import java.util.Scanner;
public class ScheduleApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskFactory factory = new TaskFactory();
        ScheduleManager manager = ScheduleManager.getInstance();
        manager.addObserver(new ConflictObserver());
        while (true) {
            System.out.println("\n=== Astronaut Daily Schedule Organizer ===");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View Tasks");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();
                    System.out.print("Enter start time (HH:MM): ");
                    String start = sc.nextLine();
                    System.out.print("Enter end time (HH:MM): ");
                    String end = sc.nextLine();
                    System.out.print("Enter priority (High/Medium/Low): ");
                    String priority = sc.nextLine();
                    Task task = factory.createTask(desc, start, end, priority);
                    manager.addTask(task);
                    break;
                case "2":
                    System.out.print("Enter task description to remove: ");
                    String rem = sc.nextLine();
                    manager.removeTask(rem);
                    break;
                case "3":
                    manager.viewTasks();
                    break;
                case "4":
                    System.out.println("Exiting... Bye 👋");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}