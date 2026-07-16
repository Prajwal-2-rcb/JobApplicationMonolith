package com.embarkX.firstJobApp.Service;


import com.embarkX.firstJobApp.DTOs.JobRequest;
import com.embarkX.firstJobApp.Entity.Job;


import java.util.List;

public interface JobService {


    void addJob( JobRequest jobRequest);

    List<Job> getAllJobs();

    Job getJobById(Long id);

    void deleteJob(Long id);

    Job updateJob(Long id,  JobRequest jobRequest);
}
