package schedule.manager;
import schedule.model.Task;
import schedule.observer.Observer;
import java.util.*;
public class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks;
    private List<Observer> observers;
    private ScheduleManager() {
        tasks = new ArrayList<>();
        observers = new ArrayList<>();
    }
    public static ScheduleManager getInstance() {
        if (instance == null) { instance = new ScheduleManager(); }
        return instance;
    }
    public void addObserver(Observer obs) { observers.add(obs); }
    public boolean addTask(Task task) {
        if (task == null) return false;
        for (Task t : tasks) {
            if (!(task.getEndTime().isBefore(t.getStartTime()) || task.getStartTime().isAfter(t.getEndTime()))) {
                for (Observer obs : observers) { obs.notifyConflict(task, t); }
                return false;
            }
        }
        tasks.add(task);
        System.out.println("✅ Task added successfully: " + task.getDescription());
        return true;
    }
    public boolean removeTask(String description) {
        Iterator<Task> it = tasks.iterator();
        while (it.hasNext()) {
            Task t = it.next();
            if (t.getDescription().equalsIgnoreCase(description)) {
                it.remove();
                System.out.println("🗑️ Task removed: " + description);
                return true;
            }
        }
        System.out.println("❌ Error: Task not found.");
        return false;
    }
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
            return;
        }
        Collections.sort(tasks);
        for (Task t : tasks) { System.out.println(t); }
    }
}