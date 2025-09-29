package schedule.factory;
import schedule.model.Task;
import java.time.LocalTime;
public class TaskFactory {
    public Task createTask(String description, String start, String end, String priority) {
        try {
            LocalTime startTime = LocalTime.parse(start);
            LocalTime endTime = LocalTime.parse(end);
            if (endTime.isBefore(startTime)) throw new IllegalArgumentException("End time must be after start time");
            return new Task(description, startTime, endTime, priority);
        } catch (Exception e) {
            System.out.println("Error: Invalid time format (expected HH:MM)");
            return null;
        }
    }
}