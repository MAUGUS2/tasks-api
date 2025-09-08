package com.maugus.tasks.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.maugus.tasks.api.repository.TaskRepository;

/**
 * Web Controller for serving HTML pages.
 * Provides a professional web interface for the Task API.
 */
@Controller
public class WebController {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("taskCount", taskRepository.count());
        return "index";
    }
    
    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        return "admin";
    }
}