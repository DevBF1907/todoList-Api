package brenno.todoList.controller;

import brenno.todoList.model.Task;
import brenno.todoList.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){this.taskService = taskService;}

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task){
        Task savedTask = taskService.save(task);
        return  ResponseEntity.ok(task);
    }
    
    @GetMapping
    public ResponseEntity<List<Task>> findAll(){
        List<Task> tasks = taskService.findAll();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Task> findById(@PathVariable Long id){
        Optional<Task> task = taskService.findById(id);
       return task.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
        if(taskService.findById(id).isPresent()){
            taskService.deleteById(id);

            return ResponseEntity.ok().build();
        }
            return ResponseEntity.notFound().build();
    }
    
   @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id,  @RequestBody Task task){
        Task updateTask = taskService.update(id , task);
        return updateTask != null ? ResponseEntity.ok(updateTask) : ResponseEntity.notFound().build();
    }

    @GetMapping("/status/{completed}")
    public ResponseEntity<List<Task>> findByCompleted(@PathVariable boolean completed) {
        List<Task> tasks = taskService.findByCompleted(completed);
        return ResponseEntity.ok(tasks);
    }

}
