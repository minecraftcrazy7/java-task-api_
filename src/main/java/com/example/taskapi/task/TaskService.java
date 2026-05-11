package com.example.taskapi.task;

import com.example.taskapi.common.TaskNotFoundException;
import com.example.taskapi.task.dto.CreateTaskRequest;
import com.example.taskapi.task.dto.TaskResponse;
import com.example.taskapi.task.dto.UpdateStatusRequest;
import com.example.taskapi.task.dto.UpdateTaskRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Page<TaskResponse> list(TaskStatus status, Pageable pageable) {
        Page<Task> tasks = status == null
                ? taskRepository.findAll(pageable)
                : taskRepository.findByStatus(status, pageable);
        return tasks.map(this::toResponse);
    }

    public TaskResponse getById(Long id) {
        return toResponse(findEntity(id));
    }

    public TaskResponse create(CreateTaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(TaskStatus.TODO);
        return toResponse(taskRepository.save(task));
    }

    public TaskResponse update(Long id, UpdateTaskRequest request) {
        Task task = findEntity(id);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        return toResponse(taskRepository.save(task));
    }

    public TaskResponse updateStatus(Long id, UpdateStatusRequest request) {
        Task task = findEntity(id);
        task.setStatus(request.getStatus());
        return toResponse(taskRepository.save(task));
    }

    public void delete(Long id) {
        Task task = findEntity(id);
        taskRepository.delete(task);
    }

    private Task findEntity(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    private TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
