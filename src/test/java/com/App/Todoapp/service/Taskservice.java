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


}
