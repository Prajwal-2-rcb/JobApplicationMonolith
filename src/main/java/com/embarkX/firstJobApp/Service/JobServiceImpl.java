package com.embarkX.firstJobApp.Service;

import com.embarkX.firstJobApp.DTOs.JobRequest;
import com.embarkX.firstJobApp.Entity.Company;
import com.embarkX.firstJobApp.Entity.Job;
import com.embarkX.firstJobApp.Repository.CompanyRepository;
import com.embarkX.firstJobApp.Repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    private final CompanyRepository companyRepository;

    @Override
    public void addJob(JobRequest jobRequest) {

        Company company = companyRepository.findById(jobRequest.getCompanyId())
                .orElseThrow(() ->
                        new RuntimeException("Company not found with id: " + jobRequest.getCompanyId()));


        Job job = convertToJob(jobRequest, company);
        jobRepository.save(job);

    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));
    }

    @Override
    public void deleteJob(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new RuntimeException("Job not found with id: " + id);
        }
        jobRepository.deleteById(id);
    }

    @Override
    public Job updateJob(Long id, JobRequest jobRequest) {
        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));
        existingJob.setTitle(jobRequest.getTitle());
        existingJob.setDescription(jobRequest.getDescription());
        existingJob.setLocation(jobRequest.getLocation());
        existingJob.setMinSalary(jobRequest.getMinSalary());
        existingJob.setMaxSalary(jobRequest.getMaxSalary());
        return  jobRepository.save(existingJob);

    }

    public Job convertToJob(JobRequest jobRequest, Company company) {

        return Job.builder()
                .title(jobRequest.getTitle())
                .description(jobRequest.getDescription())
                .location(jobRequest.getLocation())
                .minSalary(jobRequest.getMinSalary())
                .maxSalary(jobRequest.getMaxSalary())
                .company(company)
                .build();
    }
}
