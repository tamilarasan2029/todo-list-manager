import com.project.todo.model.Task;
import com.project.todo.service.TaskService;

public class Main {

    public static void main(String[] args) {

        TaskService service = new TaskService();

        service.addTask(new Task(1, "Learn Java"));
        service.addTask(new Task(2, "Learn GitHub"));

        service.completeTask(1);

        service.showTasks();
    }
}