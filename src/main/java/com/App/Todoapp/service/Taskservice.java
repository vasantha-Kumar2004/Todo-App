package com.App.Todoapp.service;

import com.App.Todoapp.models.Task;
import com.App.Todoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class Taskservice {

    private final TaskRepository taskRepository;

    public Taskservice(TaskRepository taskRepository){
        this.taskRepository=taskRepository;

    }
    public List<Task> getalltasks() {
        return taskRepository.findAll();
    }


    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task);
    }

    public void deletetask(Long id) {
        taskRepository.deleteById(id);
    }

    public void toggletask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("invalid task id"));
                task.setCompleted(!task.isCompleted());
        taskRepository.save(task);
    }
}

