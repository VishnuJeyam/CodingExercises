package schedule.observer;
import schedule.model.Task;
public interface Observer {
    void notifyConflict(Task task, Task conflictTask);
}