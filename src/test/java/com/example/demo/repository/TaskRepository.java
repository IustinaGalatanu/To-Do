package com.example.demo.repository;

import com.example.demo.model.Task;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TaskRepository {

    private Map<UUID, Task> tasks= new HashMap<>();

    public List<Task> findAll(){
        return new ArrayList<>(tasks.values());
    }

    public Task save(Task task){
        tasks.put(task.getId(),task);
        return task;
    }

    public Optional<Task> findById(UUID id){
        return Optional.ofNullable(tasks.get(id));
    }

    public void deleteById(UUID id){
        tasks.remove(id);
    }


}
