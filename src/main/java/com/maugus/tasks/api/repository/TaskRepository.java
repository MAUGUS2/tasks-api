package com.maugus.tasks.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.maugus.tasks.api.model.Task;

/**
 * Repository interface for Task entity.
 * Provides CRUD operations through Spring Data JPA.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
}