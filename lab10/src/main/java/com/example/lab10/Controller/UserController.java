package com.example.lab10.Controller;

import com.example.lab10.ApiResponse.ApiResponse;
import com.example.lab10.Model.User;
import com.example.lab10.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.status(200).body(users);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user) {

        String result = userService.addUser(user);
        switch (result) {
            case "user added successfully":
                return ResponseEntity.status(200).body(new ApiResponse("user added successfully"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @Valid @RequestBody User user) {

        String result = userService.updateUser(id, user);

        switch (result) {
            case "updated successfully":
                return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));

            case "user not found":
                return ResponseEntity.status(400).body(new ApiResponse("user not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {

        String result = userService.deleteUser(id);

        switch (result) {
            case "deleted successfully":
                return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));

            case "user not found":
                return ResponseEntity.status(400).body(new ApiResponse("user not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }
}
