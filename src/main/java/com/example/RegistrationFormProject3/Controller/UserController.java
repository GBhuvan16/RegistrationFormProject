package com.example.RegistrationFormProject3.Controller;
import com.example.RegistrationFormProject3.DTO.UserDto;
import com.example.RegistrationFormProject3.Model.User;
import com.example.RegistrationFormProject3.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/user")
@RestController
public class UserController {
    @Autowired
    private UserService userService;
//    @GetMapping("/details")
//    public List<User> getUserdetails(){
//        return userService.getUser();
//
//
//    }




    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginUser(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        try {
            UserDto loggedInUser = userService.loginUser(user);

            response.put("status", HttpStatus.OK.value());
            response.put("message", "Login successful ✅");
            response.put("token", loggedInUser.getToken());
            response.put("username", loggedInUser.getUserName());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            response.put("status", HttpStatus.UNAUTHORIZED.value());
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }


    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> addUser(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        try {
            UserDto savedUser=userService.addUser(user);

            response.put("status", HttpStatus.OK.value());
            response.put("message", "Successfully registered 😊");
            response.put("token", savedUser.getToken());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("status", HttpStatus.CONFLICT.value());
            response.put("message","Use is already exits,Try with another E-Mail");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
    }
    @GetMapping("/details")
    public ResponseEntity<Map<String, Object>> getUserDetails() {
        List<UserDto> users = userService.getAllUsers();

        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.OK.value());
        response.put("message", "Users fetched successfully");
        response.put("data", users);

        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

}
