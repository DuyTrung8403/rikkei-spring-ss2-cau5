package ra.edu.ss2cau2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.ss2cau2.models.Task;
import ra.edu.ss2cau2.models.User;
import ra.edu.ss2cau2.repositories.TaskRepository;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;

    @Autowired
    public TaskService(TaskRepository taskRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }

    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    public Task addTask(Task task) {
        User user =  userService.findUserById(task.getAssignedTo());
        if(user != null) {
            taskRepository.addTask(task);
            return task;
        }else {
            return null;
        }
    }

    public Task updateTask(Integer id, Task task) {
        return taskRepository.save(id, task);
    }

    public Task deleteTask(Integer id) {
        return taskRepository.deleteById(id);
    }
}
