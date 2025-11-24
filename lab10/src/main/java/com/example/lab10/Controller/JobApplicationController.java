package com.example.lab10.Controller;

import com.example.lab10.ApiResponse.ApiResponse;
import com.example.lab10.Model.JobApplication;
import com.example.lab10.Service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("api/v1/jobapp")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllApplications() {
        List<JobApplication> apps = jobApplicationService.getAllJobs();
        return ResponseEntity.status(200).body(apps);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addJob(@Valid @RequestBody JobApplication jobApplication) {

        String result = jobApplicationService.addJob(jobApplication);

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
    public ResponseEntity<?> updateJob(@PathVariable Integer id, @Valid @RequestBody JobApplication jobApplication) {

        String result = jobApplicationService.updateJobs(id, jobApplication);

        switch (result) {
            case "updated successfully":
                return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));

            case "null user":
                return ResponseEntity.status(400).body(new ApiResponse("null user"));

            case "null job":
                return ResponseEntity.status(400).body(new ApiResponse("null job"));

            case "you are not allowed to update":
                return ResponseEntity.status(400).body(new ApiResponse("you are not allowed to update"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJob(@PathVariable Integer id) {

        String result = jobApplicationService.deleteJobs(id);

        switch (result) {
            case "deleted successfully":
                return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));

            case "we didnt find your job please check again":
                return ResponseEntity.status(400).body(new ApiResponse("we didnt find your job please check again"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }
}
