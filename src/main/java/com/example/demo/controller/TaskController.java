package com.example.demo.controller;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Laravel: marks this as an API Controller
@RequestMapping("/api/tasks") // Laravel: Route::prefix('api/tasks')
@CrossOrigin(origins = "http://localhost:3000") // Allows your React app to talk to this API
public class TaskController {

    @Autowired // Laravel: Dependency Injection ($this->repo = $repo)
    private TaskRepository taskRepository;

    // GET /api/tasks (Laravel: Route::get('/', [TaskController::class, 'index']))
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // POST /api/tasks (Laravel: Route::post('/', [TaskController::class, 'store']))
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }

    // DELETE /api/tasks/{id} (Laravel: Route::delete('/{id}',
    // [TaskController::class, 'destroy']))
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
    }
}