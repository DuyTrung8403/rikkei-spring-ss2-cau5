package ra.edu.ss2cau2.repositories;

import org.springframework.stereotype.Repository;
import ra.edu.ss2cau2.models.Task;
import ra.edu.ss2cau2.models.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>(Arrays.asList(
            new Task(1, "Thiết kế API hệ thống", "high", "completed", 1),
            new Task(2, "Tạo database PostgreSQL", "high", "in_progress", 1),
            new Task(3, "Dựng Layout FE Angular", "medium", "todo", 2),
            new Task(4, "Xử lý Formly Angular", "high", "in_progress", 2),
            new Task(5, "Viết Unit Test cho Java", "low", "todo", 3),
            new Task(6, "Cấu hình Spring Boot Security", "high", "todo", 1),
            new Task(7, "Sửa lỗi giật UI trên Mobile", "medium", "in_progress", 3),
            new Task(8, "Tối ưu câu truy vấn JDBC", "medium", "todo", 1),
            new Task(9, "Viết tài liệu Postman", "low", "completed", 2),
            new Task(10, "Review code và Merge nhánh", "high", "todo", 1)
    ));

    public List<Task> findAll() {
        return tasks;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public Task findById(Integer id) {
        return tasks.stream().filter(task -> task.getId().equals(id)).findFirst().orElse(null);
    }

    public Task deleteById(Integer id) {
        Task taskFound = findById(id);
        if (taskFound != null) {
            tasks.remove(taskFound);
            return taskFound;
        } else {
            return null;
        }
    }

    public Task save(Integer id, Task task) {
        Task taskFound = findById(id);
        if (taskFound != null) {
            taskFound.setTitle(task.getTitle());
            taskFound.setDescription(task.getDescription());
            taskFound.setPriority(task.getPriority());
            taskFound.setAssignedTo(task.getAssignedTo());
            return task;
        } else {
            return null;
        }
    }
}
