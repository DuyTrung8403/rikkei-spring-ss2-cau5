package ra.edu.ss2cau2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.ss2cau2.models.Task;
import ra.edu.ss2cau2.repositories.TaskRepository;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }
}
