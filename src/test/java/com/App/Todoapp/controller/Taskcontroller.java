package com.App.Todoapp.controller;


import com.App.Todoapp.models.Task;
import com.App.Todoapp.service.Taskservice;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;




import java.util.List;

@Controller
@RequestMapping("/tasks")


public class Taskcontroller {

    private Taskservice taskservice;

    public Taskcontroller(Taskservice taskservice){
        this.taskservice=taskservice;

    }
    @GetMapping
    public String gettasks(Model model){
        List<Task> tasks = taskservice.getalltasks();
        model.addAttribute("tasks",tasks);
        return "tasks";

    }



}
