package ra.edu.ss2cau2.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ss2cau2.models.Task;
import ra.edu.ss2cau2.services.TaskService;

import java.util.List;

@RestController
@RequestMapping("api/v1/tasks")
public class TaskController {
    private final TaskService service;

    @Autowired
    public TaskController( TaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<Task> getTasks() {
        return this.service.findAllTasks();
    }
}
