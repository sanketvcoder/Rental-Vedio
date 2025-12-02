package com.crio.reantalVideo.Mapper;

import com.crio.reantalVideo.Model.User;
import com.crio.reantalVideo.DTO.UserRequestDTO;
import com.crio.reantalVideo.DTO.UserResponseDTO;

public class UserMapper {

    public static User toEntity(UserRequestDTO dto) {
        if (dto == null) return null;
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        if (dto.getRole() != null) {
            try { user.setRole(User.Role.valueOf(dto.getRole())); } catch (Exception e) { /* ignore */ }
        }
        return user;
    }

    public static UserResponseDTO toDTO(User user) {
        if (user == null) return null;
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setRole(user.getRole() != null ? user.getRole().name() : null);
        return dto;
    }
}
