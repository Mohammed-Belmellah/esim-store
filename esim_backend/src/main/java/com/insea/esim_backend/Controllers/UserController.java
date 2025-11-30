package com.insea.esim_backend.Controllers;

import com.insea.esim_backend.DTOs.UserDTO;
import com.insea.esim_backend.entity.User;
import com.insea.esim_backend.mappers.UserMapper;
import com.insea.esim_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4500", allowCredentials = "true")
    @RestController
    @RequestMapping("/api/users")
    public class UserController {

        private final UserService userService;
        private final UserMapper mapper;


        @Autowired
        public UserController(UserService userService, UserMapper mapper) {
            this.userService = userService;
            this.mapper = mapper;
        }

        @PostMapping
        public User createUser(@RequestBody User user) {
            return userService.saveUser(user);
        }

        @GetMapping
        public List<UserDTO> getAllUsers() {
            return userService.getAllUsers();
        }

        @GetMapping("/{id}")
        public UserDTO getUserById(@PathVariable Long id) {
            return userService.getUserById(id);
        }

        @PutMapping("/{id}")
        public User updateUser(@PathVariable Long id, @RequestBody User user) {
            return userService.updateUser(id, user);
        }

        @DeleteMapping("/{id}")
        public void deleteUser(@PathVariable Long id) {
            userService.deleteUser(id);
        }
    }

