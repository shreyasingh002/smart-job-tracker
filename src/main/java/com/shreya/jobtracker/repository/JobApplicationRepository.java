package com.shreya.jobtracker.repository;
import com.shreya.jobtracker.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByStatus(JobApplication.Status status);
    List<JobApplication> findByLastUpdatedBeforeAndStatusNotIn(LocalDate date, List<JobApplication.Status> statuses);
    long countByStatus(JobApplication.Status status);
}
