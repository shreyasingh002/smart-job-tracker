package com.shreya.jobtracker.service;
import com.shreya.jobtracker.model.JobApplication;
import com.shreya.jobtracker.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;
@Service
public class JobApplicationService {
    private final JobApplicationRepository repo;
    public JobApplicationService(JobApplicationRepository repo) { this.repo = repo; }
    public JobApplication create(JobApplication app) { return repo.save(app); }
    public List<JobApplication> list(JobApplication.Status status) {
        return status == null ? repo.findAll() : repo.findByStatus(status);
    }
    public JobApplication updateStatus(Long id, JobApplication.Status status) {
        JobApplication app = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Application not found: " + id));
        app.setStatus(status);
        return repo.save(app);
    }
    public List<JobApplication> followUps() {
        return repo.findByLastUpdatedBeforeAndStatusNotIn(LocalDate.now().minusDays(7),
            List.of(JobApplication.Status.OFFER, JobApplication.Status.REJECTED));
    }
    public Map<String, Object> stats() {
        long total = repo.count();
        long responded = total - repo.countByStatus(JobApplication.Status.APPLIED);
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("total", total);
        for (JobApplication.Status s : JobApplication.Status.values()) stats.put(s.name(), repo.countByStatus(s));
        stats.put("responseRatePercent", total == 0 ? 0 : Math.round(responded * 100.0 / total));
        return stats;
    }
}
