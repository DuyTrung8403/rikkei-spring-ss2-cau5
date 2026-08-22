package ra.edu.ss2cau2.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ss2cau2.models.Task;
import ra.edu.ss2cau2.services.TaskService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/tasks")
public class TaskController {
    private final TaskService service;

    @Autowired
    public TaskController( TaskService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(
        @RequestParam(name = "title", required = false) String title
    ) {
        List<Task> allTasks = service.findAllTasks();
        if(title == null || title.trim().isEmpty()) {
            return ResponseEntity.ok(allTasks);
        }
        List<Task> filteredTasks = allTasks.stream()
                .filter(task -> task.getTitle() != null &&
                        task.getTitle().toLowerCase().contains(title.trim().toLowerCase()))
                .toList();
        return ResponseEntity.ok(filteredTasks);
    }

    @PostMapping
    public ResponseEntity<?> addTask(@RequestBody Task task) {
        Task newTask = service.addTask(task);
        if(newTask != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(newTask);
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Không tìm thấy id người dùng");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Integer id, @RequestBody Task task) {
        Task updatedTask = service.updateTask(id, task);
        if(updatedTask != null) {
            return ResponseEntity.status(HttpStatus.OK).body(updatedTask);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cập nhật không thành công do không tồn tại task");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Integer id) {
        Task deletedTask = service.deleteTask(id);
        if (deletedTask != null) {
            return ResponseEntity.status(HttpStatus.OK).body(deletedTask);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Xóa không thành công do không tồn tại task");
        }
    }
}
