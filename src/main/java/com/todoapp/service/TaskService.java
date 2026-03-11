package com.todoapp.service;

import java.util.List;
import com.todoapp.entity.Task;

public interface TaskService {

    List<Task> getAllTasks();

    void saveTask(Task task);

    void deleteTask(int id);

}