package ra.edu.ss2cau2.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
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
}
