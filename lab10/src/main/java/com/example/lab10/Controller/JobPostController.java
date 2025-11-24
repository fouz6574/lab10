package com.example.lab10.Controller;

import com.example.lab10.ApiResponse.ApiResponse;
import com.example.lab10.Model.JobPost;
import com.example.lab10.Service.JobPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("api/v1/jobpost")
@RequiredArgsConstructor
public class JobPostController {

    private final JobPostService jobPostService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllJobPost() {
        List<JobPost> jobPosts = jobPostService.getAllJobPost();
        return ResponseEntity.status(200).body(jobPosts);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addJobPost(@Valid @RequestBody JobPost jobPost) {

        String result = jobPostService.addJobPost(jobPost);

        switch (result) {
            case "added successfully":
                return ResponseEntity.status(200).body(new ApiResponse("added successfully"));

            case "null user":
                return ResponseEntity.status(400).body(new ApiResponse("null user"));

            case "you are not allowed to add":
                return ResponseEntity.status(400).body(new ApiResponse("you are not allowed to add"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateJobPost(@PathVariable Integer id, @Valid @RequestBody JobPost jobPost) {

        String result = jobPostService.updateJobPost(id, jobPost);

        switch (result) {
            case "updated successfully":
                return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));

            case "null user":
                return ResponseEntity.status(400).body(new ApiResponse("null user"));

            case "null job post":
                return ResponseEntity.status(400).body(new ApiResponse("null job post"));

            case "you are not allowed to update":
                return ResponseEntity.status(400).body(new ApiResponse("you are not allowed to update"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJobPost(@PathVariable Integer id) {

        String result = jobPostService.deleteJobPost(id);

        switch (result) {
            case "deleted successfully":
                return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));

            case "null job post":
                return ResponseEntity.status(400).body(new ApiResponse("null job post"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }
}
