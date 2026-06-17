package com.lockedIn.lockedIn_backend.service;

import com.lockedIn.lockedIn_backend.dto.TaskRequest;
import com.lockedIn.lockedIn_backend.dto.TaskResponse;
import com.lockedIn.lockedIn_backend.entity.Task;
import com.lockedIn.lockedIn_backend.repository.TaskRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    final TaskRepo taskRepo;
    public TaskService(TaskRepo taskRepo){
        this.taskRepo = taskRepo;
    }

    public void addTask(TaskRequest taskRequest){
        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setCreatedAt(java.time.LocalDateTime.now());
        task.setCompleted(false);
        taskRepo.save(task);
    }

    public void completeTask(Long id){
        Optional<Task> task = taskRepo.findById(id);
        if(task.isPresent()){
            if(!task.get().getCompleted()){
                task.get().setCompleted(true);
                task.get().setCompletedAt(java.time.LocalDateTime.now());
                taskRepo.save(task.get());
            }else{
                throw new RuntimeException("task is already completed");
            }
        }else{
            throw new RuntimeException("Task not found");
        }
    }

    public void deleteTask(Long id){
        Optional<Task> task = taskRepo.findById(id);
        if(task.isPresent()){
            taskRepo.deleteById(id);
        }else{
            throw new RuntimeException("Task not found");
        }
    }

    public List<TaskResponse> getAllTask(){
        List<Task> tasks = taskRepo.findAll();
        List<TaskResponse> taskResponses = new ArrayList<>();
        for(Task num : tasks){
            taskResponses.add(new TaskResponse(num.getId(), num.getTitle(), num.getCompleted()));
        }
        return taskResponses;
    }

}
