package com.maxpo.rest_service;

import org.springframework.stereotype.Service;


import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;
@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getTasks() {
        return repository.findAll();
    }

    public Optional<Task> getTask(Long id) {
        return repository.findById(id);
    }

    public Task createTask(Task task) {
        return repository.save(task);
    }

    public Optional<Task> updateTask(Long id, Task newTask) {
        return repository.findById(id).map(task -> {
            task.setTitle(newTask.getTitle());
            task.setDescription(newTask.getDescription());
            task.setStatus(newTask.getStatus());
            return repository.save(task);
        });
    }
    
    private boolean isValidStatus(String status) {
        return status != null && 
               (status.equals("todo") || 
                status.equals("in_progress") || 
                status.equals("done"));
    }
    public Optional<Task> partialUpdate(Long id, Map<String, Object> updates) {
        return repository.findById(id).map(task -> {
            updates.forEach((key, value) -> {
                switch (key) {
                    case "title":
                        if (value != null) {
                            task.setTitle(value.toString());
                        }
                        break;
                    case "description":
                        if (value != null) {
                            task.setDescription(value.toString());
                        }
                        break;
                    case "status":
                        if (value != null) {
                            String status = value.toString();
                            if (isValidStatus(status)) {
                                task.setStatus(status);
                            } else {
                                throw new IllegalArgumentException(
                                    "Invalid status value. Must be 'todo', 'in_progress' or 'done'"
                                );
                            }
                        }
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown field: " + key);
                }
            });
            return repository.save(task);
        });
    }

    public void deleteTask(Long id) {
        repository.deleteById(id);
    }
}
