package com.shreya.jobtracker.controller;
import com.shreya.jobtracker.model.JobApplication;
import com.shreya.jobtracker.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {
    private final JobApplicationService service;
    public JobApplicationController(JobApplicationService service) { this.service = service; }
    @PostMapping public ResponseEntity<JobApplication> create(@Valid @RequestBody JobApplication app) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(app));
    }
    @GetMapping public List<JobApplication> list(@RequestParam(required = false) JobApplication.Status status) {
        return service.list(status);
    }
    @PutMapping("/{id}/status") public JobApplication updateStatus(@PathVariable Long id, @RequestParam JobApplication.Status status) {
        return service.updateStatus(id, status);
    }
    @GetMapping("/follow-ups") public List<JobApplication> followUps() { return service.followUps(); }
    @GetMapping("/stats") public Map<String, Object> stats() { return service.stats(); }
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> notFound(NoSuchElementException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
    }
}
