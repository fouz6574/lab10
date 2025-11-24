package com.example.lab10.Service;

import com.example.lab10.Model.JobPost;
import com.example.lab10.Model.User;
import com.example.lab10.Repository.JobPostRepository;
import com.example.lab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {

    private final JobPostRepository jobPostRepository;
    private final UserRepository userRepository;

    public List<JobPost> getAllJobPost() {
        return jobPostRepository.findAll();
    }

    public String addJobPost(JobPost jobPost) {

        User user = userRepository.findById(jobPost.getUserId()).orElse(null);

        if (user == null) {
            return "null user";
        }

        if (user.getRole().equalsIgnoreCase("EMPLOYER")) {
            jobPostRepository.save(jobPost);
            return "added successfully";
        } else {
            return "you are not allowed to add";
        }
    }

    public String updateJobPost(Integer id, JobPost jobPost) {

        User user = userRepository.findById(jobPost.getUserId()).orElse(null);
        if (user == null) {
            return "null user";
        }

        JobPost oldJobPost = jobPostRepository.findById(id).orElse(null);
        if (oldJobPost == null) {
            return "null job post";
        }

        if (user.getRole().equalsIgnoreCase("EMPLOYER")) {

            oldJobPost.setTitle(jobPost.getTitle());
            oldJobPost.setDescription(jobPost.getDescription());
            oldJobPost.setLocation(jobPost.getLocation());
            oldJobPost.setSalary(jobPost.getSalary());
            oldJobPost.setPostingDate(jobPost.getPostingDate());
            oldJobPost.setUserId(jobPost.getUserId());

            jobPostRepository.save(oldJobPost);
            return "updated successfully";

        } else {
            return "you are not allowed to update";
        }
    }

    public String deleteJobPost(Integer id) {

        JobPost oldJobPost = jobPostRepository.findById(id).orElse(null);
        if (oldJobPost == null) {
            return "null job post";
        }

        jobPostRepository.delete(oldJobPost);
        return "deleted successfully";
    }
}
