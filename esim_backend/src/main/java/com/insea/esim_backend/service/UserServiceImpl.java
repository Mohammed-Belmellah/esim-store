package com.insea.esim_backend.service;

import com.insea.esim_backend.DTOs.UserDTO;
import com.insea.esim_backend.entity.User;
import com.insea.esim_backend.exceptions.RessourceIntrouvableException;
import com.insea.esim_backend.mappers.UserMapper;
import com.insea.esim_backend.repo.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private  UserRepo userRepo;
    private UserMapper userMapper;






    @Override
    public User saveUser(User user) {
        return userRepo.save(user);
    }

    @Override
    public UserDTO getUserById(Long id) {
        UserDTO userDTO= new UserDTO();
        User user = userRepo.findById(id).orElseThrow(() -> new RessourceIntrouvableException("Utilisateur introuvable avec l'id: " + id));
        userDTO=userMapper.toDto(user);
        return userDTO;
    }

    @Override
    public List<UserDTO> getAllUsers() {
        List<User> users= userRepo.findAll();
        List<UserDTO> userDTOS = users.stream().map(user -> userMapper.toDto(user)).collect(Collectors.toList());
        return userDTOS;

    }

    @Override
    public User updateUser(Long id, User user) {
        User existing = userRepo.findById(id).orElseThrow(() -> new RessourceIntrouvableException("Utilisateur introuvable avec l'id: " + id));
        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());
        existing.setPassword(user.getPassword());
        return userRepo.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
    @Override
    public User getUserByEmail(String email){
        return userRepo.findByEmail(email).orElseThrow(() -> new RessourceIntrouvableException("Utilisateur introuvable"));
    }
}
