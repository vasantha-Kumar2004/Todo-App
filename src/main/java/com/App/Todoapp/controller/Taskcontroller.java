package com.App.Todoapp.controller;


import com.App.Todoapp.models.Task;
import com.App.Todoapp.service.Taskservice;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;




import java.util.List;

@Controller



public class Taskcontroller {

    private Taskservice taskservice;

    public Taskcontroller(Taskservice taskservice){
        this.taskservice=taskservice;

    }

    @GetMapping
    public String getTasks(Model model){
        List<Task> tasks = taskservice.getalltasks();
        model.addAttribute("tasks",tasks);
        return "tasks";
    }
    @PostMapping
    public String createTask(@RequestParam String title){
        taskservice.createTask(title);

        return "redirect:/";

    }

    @GetMapping("{id}/delete")
    public String deletetask(@PathVariable Long id){
        taskservice.deletetask(id);

        return "redirect:/";
    }

    @GetMapping("{id}/toggle")
    public String toggletask(@PathVariable Long id){
        taskservice.toggletask(id);

        return "redirect:/";
    }



}
