package com.example.lab10.Service;

import com.example.lab10.Model.User;
import com.example.lab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public String addUser(User user) {
        userRepository.save(user);
        return "user added successfully";
    }

    public String updateUser(Integer id, User user) {

        User oldUser = userRepository.findById(id).orElse(null);
        if (oldUser == null) {
            return "user not found";
        }

        oldUser.setName(user.getName());
        oldUser.setEmail(user.getEmail());
        oldUser.setPassword(user.getPassword());
        oldUser.setAge(user.getAge());
        oldUser.setRole(user.getRole());

        userRepository.save(oldUser);
        return "updated successfully";
    }

    public String deleteUser(Integer id) {

        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return "user not found";
        }

        userRepository.delete(user);
        return "deleted successfully";
    }
}
