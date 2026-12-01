package com.swapnil.restlab.task;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;
    
    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    // POST /api/tasks  +  @RequestBody  +  201 Created
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@RequestBody TaskRequest request) {
        if(request.title() == null || request.title().isBlank()){
            return ResponseEntity.badRequest().build();
        }

        TaskResponse created = taskService.create(request);
        URI location = URI.create("/api/tasks/"+created.id());
        return ResponseEntity.created(location).body(created);
    }

    // GET /api/tasks?status=DONE  +  @RequestParam  +  200 OK
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(@RequestParam(required = false) String status) {
        return ResponseEntity.ok(taskService.findAll(status));
    }

    // GET /api/tasks/{id}  +  @PathVariable  +  200 OK or 404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id){
        return taskService.findById(id)
               .map(ResponseEntity::ok)
               .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // PUT /api/tasks/{id}  +  @PathVariable + @RequestBody  +  200 OK or 404 Not Found
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @RequestBody TaskRequest request){
        if(request.title() == null || request.title().isBlank()){
            return ResponseEntity.badRequest().build();
        }

        return taskService.update(id, request)
               .map(ResponseEntity::ok)
               .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE /api/tasks/{id}  +  @PathVariable  +  204 No Content or 404 Not Found
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
        boolean deleted = taskService.deleteById(id);
        if(!deleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
