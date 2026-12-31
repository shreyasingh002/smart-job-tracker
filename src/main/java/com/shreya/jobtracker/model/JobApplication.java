package com.shreya.jobtracker.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
@Entity
public class JobApplication {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String company;
    @NotBlank private String role;
    private String platform;
    @Enumerated(EnumType.STRING) private Status status = Status.APPLIED;
    private LocalDate appliedDate = LocalDate.now();
    private LocalDate lastUpdated = LocalDate.now();
    public enum Status { APPLIED, SCREENING, INTERVIEW, OFFER, REJECTED }
    public Long getId() { return id; }
    public String getCompany() { return company; }
    public void setCompany(String c) { this.company = c; }
    public String getRole() { return role; }
    public void setRole(String r) { this.role = r; }
    public String getPlatform() { return platform; }
    public void setPlatform(String p) { this.platform = p; }
    public Status getStatus() { return status; }
    public void setStatus(Status s) { this.status = s; this.lastUpdated = LocalDate.now(); }
    public LocalDate getAppliedDate() { return appliedDate; }
    public LocalDate getLastUpdated() { return lastUpdated; }
}
