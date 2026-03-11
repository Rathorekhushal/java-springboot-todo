package com.todoapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todoapp.entity.Task;
import com.todoapp.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository repo;

    @Override
    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    @Override
    public void saveTask(Task task) {
        repo.save(task);
    }

    @Override
    public void deleteTask(int id) {
        repo.deleteById(id);
    }
}