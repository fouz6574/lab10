package com.example.lab10.Service;

import com.example.lab10.Model.JobApplication;
import com.example.lab10.Model.User;
import com.example.lab10.Repository.JobApplicationRepository;
import com.example.lab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;

    public List<JobApplication> getAllJobs() {
        return jobApplicationRepository.findAll();
    }

    public String addJob(JobApplication jobApplication) {

        User user = userRepository.findById(jobApplication.getUserId()).orElse(null);
        if (user == null) {
            return "null user";
        }

        if (user.getRole().equalsIgnoreCase("JOB_SEEKER")) {
            jobApplicationRepository.save(jobApplication);
            return "added successfully";
        } else {
            return "you are not allowed to add";
        }
    }

    public String updateJobs(Integer id, JobApplication jobApplication) {

        User user = userRepository.findById(jobApplication.getUserId()).orElse(null);
        if (user == null) {
            return "null user";
        }

        JobApplication oldJob = jobApplicationRepository.findById(id).orElse(null);
        if (oldJob == null) {
            return "null job";
        }

        if (user.getRole().equalsIgnoreCase("JOB_SEEKER")) {

            oldJob.setJobPostId(jobApplication.getJobPostId());
            oldJob.setUserId(jobApplication.getUserId());

            jobApplicationRepository.save(oldJob);
            return "updated successfully";

        } else {
            return "you are not allowed to update";
        }
    }

    public String deleteJobs(Integer id) {

        JobApplication oldJob = jobApplicationRepository.findById(id).orElse(null);
        if (oldJob == null) {
            return "we didnt find your job please check again";
        }

        jobApplicationRepository.delete(oldJob);
        return "deleted successfully";
    }
}
