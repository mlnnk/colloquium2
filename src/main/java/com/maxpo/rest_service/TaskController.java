package com.maxpo.rest_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

import java.util.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

	@Autowired
	public TaskService taskService;
	
	@GetMapping 
	public ResponseEntity<List<Task>> getTasks() { 
		 return ResponseEntity.ok(taskService.getTasks());
	}; 
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Task> getTask(@PathVariable Long id){
		 return taskService.getTask(id) .map(ResponseEntity::ok) .orElse(ResponseEntity.notFound().build());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTask(@PathVariable Long id){
		taskService.deleteTask(id);
		return ResponseEntity.noContent().build();
	}
	
	
	 @PostMapping
	 public ResponseEntity<Task> createTask(@RequestBody @Valid Task task)
	 {
		 
		 taskService.createTask(task);
		 return ResponseEntity.status(HttpStatus.CREATED).body(task);
		 }
	 
	
	 @PutMapping("/{id}")
	 public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody @Valid Task newTask) {
	     Optional<Task> optional = taskService.getTask(id);
	     if (optional.isPresent()) {
	         Task task = optional.get();
	         task.setTitle(newTask.getTitle());
	         task.setDescription(newTask.getDescription());
	         task.setStatus(newTask.getStatus());
	         return ResponseEntity.ok(task);
	     } else {
	         return ResponseEntity.notFound().build();
	     }
	 }
	 
	 
	 @PatchMapping("/{id}")
	 public ResponseEntity<Task> partialUpdateTask(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
	     Optional<Task> updatedTask = taskService.partialUpdate(id, updates);
	     return updatedTask
	             .map(ResponseEntity::ok)
	             .orElse(ResponseEntity.notFound().build());
	 }

	
	
}
