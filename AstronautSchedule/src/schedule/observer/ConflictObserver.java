package schedule.observer;
import schedule.model.Task;
public class ConflictObserver implements Observer {
    @Override
    public void notifyConflict(Task task, Task conflictTask) {
        System.out.println("⚠️ Conflict detected: '" + task.getDescription() + 
                           "' overlaps with existing task '" + conflictTask.getDescription() + "'");
    }
}