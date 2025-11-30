package com.insea.esim_backend.mappers;

import com.insea.esim_backend.DTOs.UserDTO;
import com.insea.esim_backend.entity.User;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class UserMapper {
    public UserDTO toDto(User entity) {
        if (entity == null) return null;
        UserDTO dto = new UserDTO(null, null, null);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public User toEntity(UserDTO dto) {
        if (dto == null) return null;
        User user = new User();
        BeanUtils.copyProperties(dto, user);
        return user;
    }
}
