package com.todoapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.todoapp.entity.Task;
import com.todoapp.service.TaskService;

@Controller
public class TaskController {

    @Autowired
    private TaskService service;

    @GetMapping("/")
    public String viewHomePage(Model model) {

        List<Task> list = service.getAllTasks();
        model.addAttribute("tasks", list);

        model.addAttribute("task", new Task());

        return "index";
    }

    @PostMapping("/save")
    public String saveTask(@ModelAttribute Task task) {

        service.saveTask(task);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable int id) {

        service.deleteTask(id);

        return "redirect:/";
    }
}
