package com.swapnil.restlab.task;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service 
public class TaskService {
    private final ConcurrentHashMap<Long, TaskResponse> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public TaskResponse create(TaskRequest request){
        long id = idGenerator.incrementAndGet();
        String normalizedStatus = (request.status() == null || request.status().isBlank())
                                  ? "PENDING" 
                                  : request.status().trim().toUpperCase();

        TaskResponse saved = new TaskResponse(id, request.title().trim(), normalizedStatus);
        store.put(id, saved);
        return saved;
    }

    public List<TaskResponse> findAll(String statusFilter){
        
        return store.values().stream()
               .filter(task -> statusFilter == null || statusFilter.isBlank()
                        || task.status().equalsIgnoreCase(statusFilter.trim()))
               .sorted(Comparator.comparing(TaskResponse::id))
               .toList();
    }

    public Optional<TaskResponse> findById(Long id){
        return Optional.ofNullable(store.get(id));
    }

    public Optional<TaskResponse> update(Long id, TaskRequest request){
        if(!store.containsKey(id)){
            return Optional.empty();
        }

        String normalizedStatus = (request.status() == null || request.status().isBlank())
                                  ? "PENDING"
                                  : request.status().trim().toUpperCase();

        TaskResponse updated = new TaskResponse(id, request.title().trim(), normalizedStatus);
        store.put(id, updated);
        return Optional.of(updated);
    }

    public boolean deleteById(Long id){
        return store.remove(id) != null;
    }
}
