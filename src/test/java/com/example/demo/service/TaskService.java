package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }
    public Task createTask(String title, String description){
        Task task=new Task(UUID.randomUUID(),title,description, false);
        return repository.save(task);
    }

    public List<Task> getAllTask(){
        return new ArrayList<>(repository.findAll());
    }

    public Optional<Task> getTaskById(UUID id){
        return repository.findById(id);
    }

    public void deleteTask(UUID id){
        repository.deleteById(id);
    }

    public boolean markAsCompleted(UUID id){
        return repository.findById(id)
                .map(task -> {task.setCompleted(true);
            repository.save(task);
            return true;
        })
                .orElse(false);

    }
}
