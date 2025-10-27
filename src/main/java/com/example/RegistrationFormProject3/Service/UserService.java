package com.example.RegistrationFormProject3.Service;

import com.example.RegistrationFormProject3.JWT.JwtUtil;
import com.example.RegistrationFormProject3.Model.User;
import com.example.RegistrationFormProject3.DTO.UserDto;
import com.example.RegistrationFormProject3.Repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    public UserDto addUser(User user) {
        if (userRepository.existsByUserName(user.getUserName())) {
            throw new RuntimeException("User already exists");
        }

        User savedUser = userRepository.save(user);
        String token = JwtUtil.generateToken(savedUser.getUserName());

        // Create DTO and add token
        UserDto userDto = convertToDTO(savedUser);
//         String token = "token_" + savedUser.getId() + "_" + System.currentTimeMillis();
        userDto.setToken(token);
        return userDto;
    }






    public UserDto loginUser(User user) {
        User existingUser = userRepository.findByUserName(user.getUserName())
                .orElseThrow(() -> new RuntimeException("    User not found "));

        if (!existingUser.getPassword().equals(user.getPassword())) {
            throw new RuntimeException("Invalid password ❌");
        }

        // Generate JWT token
        String token = JwtUtil.generateToken(existingUser.getUserName());

        // Return DTO with token
        UserDto userDto = new UserDto();
        userDto.setId(existingUser.getId());
        userDto.setUserName(existingUser.getUserName());
        userDto.setToken(token);

        return userDto;
    }


    public String deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "User deleted successfully";
        } else {
            return "User not found";
        }
    }


    private UserDto convertToDTO(User user) {
        return new UserDto();
    }
}
