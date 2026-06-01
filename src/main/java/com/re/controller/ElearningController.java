package com.re.controller;

import com.re.service.ElearningService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ElearningController {

    private final ElearningService elearningService;

    public ElearningController(ElearningService elearningService) {
        this.elearningService = elearningService;
    }

    @GetMapping("/api/resources/{id}")
    public String getResource(@PathVariable String id) {
        return elearningService.getResource(id);
    }
}
