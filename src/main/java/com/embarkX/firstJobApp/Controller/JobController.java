package com.embarkX.firstJobApp.Controller;


import com.embarkX.firstJobApp.DTOs.JobRequest;
import com.embarkX.firstJobApp.Entity.Job;
import com.embarkX.firstJobApp.Service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Job")
public class JobController {


    private final JobService jobService;

    @PostMapping("/addJob")
    public ResponseEntity<String> addJob(@Valid @RequestBody JobRequest jobRequest) {

        // Call the service layer to handle the business logic
        jobService.addJob(jobRequest);

        // Return a response indicating success
        return ResponseEntity.ok("Job added successfully");

    }

    @GetMapping("/getJobs")
    public ResponseEntity<List<Job>> getJobs() {
        // Call the service layer to retrieve the list of jobs
        List<Job> jobs = jobService.getAllJobs();

        // Return the list of jobs in the response
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/getJobById/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) {
        // Call the service layer to retrieve the job by ID
        Job job = jobService.getJobById(id);

        // Return the job in the response
        return ResponseEntity.ok(job);

    }

    @DeleteMapping("/deleteJob/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id) {
        // Call the service layer to delete the job by ID
        jobService.deleteJob(id);

        // Return a response indicating success
        return ResponseEntity.ok("Job deleted successfully");

    }


    @PutMapping("/updateJob/{id}")
    public ResponseEntity<Job> updateJob(@PathVariable Long id, @Valid @RequestBody JobRequest jobRequest) {

        Job updatedJob = jobService.updateJob(id, jobRequest);

        return ResponseEntity.ok(updatedJob);
    }


}
