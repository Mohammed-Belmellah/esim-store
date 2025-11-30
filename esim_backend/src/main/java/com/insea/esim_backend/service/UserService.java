package com.insea.esim_backend.service;

import com.insea.esim_backend.DTOs.UserDTO;
import com.insea.esim_backend.entity.User;

import java.util.List;

public interface UserService {
    User saveUser(User user);
    UserDTO getUserById(Long id);
    List<UserDTO> getAllUsers();
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    User getUserByEmail(String email);
}
