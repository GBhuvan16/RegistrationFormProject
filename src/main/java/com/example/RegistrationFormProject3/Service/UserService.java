package com.example.RegistrationFormProject3.Service;

import com.example.RegistrationFormProject3.Model.User;
import com.example.RegistrationFormProject3.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    @Autowired
    public UserRepository userRepositary;


    public List<User> getUser() {
        return userRepositary.findAll();
    }

    public User addUser(User user) {
        if (userRepositary.existsByUserName(user.getUserName())) {
            throw new RuntimeException("User already exists");
        }
        return userRepositary.save(user);
    }



    public String deleteUser(Long id) {
        if (userRepositary.existsById(id)) {
            userRepositary.deleteById(id);
            return "User deleted successfully";
        } else {
            return "User not found";
        }
    }
}
