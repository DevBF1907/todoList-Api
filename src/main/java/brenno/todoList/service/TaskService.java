package brenno.todoList.service;

import brenno.todoList.model.Task;
import brenno.todoList.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;


    public List<Task> findAll(){
        return taskRepository.findAll();
    }
    public Optional<Task> findById(long id){
        return taskRepository.findById(id);
    }

    public List<Task> findByCompleted(boolean completed){
        return taskRepository.findByCompleted(completed);
    }

    public Task save(Task task){
        return taskRepository.save(task);
    }

    public void deleteById(Long id){
       taskRepository.deleteById(id);
    }

    public Task update(Long id, Task taskDetails){
        Optional<Task> optionalTask = taskRepository.findById(id);

        if(optionalTask.isPresent()){
            Task task = optionalTask.get();
            task.setTitle(taskDetails.getTitle());
            task.setDescription(taskDetails.getDescription());
            task.setCompleted(taskDetails.isCompleted());
            return taskRepository.save(task);
        }
        return null;
    }


}

