package org.sm.springtutoadvanced.mapper;

import org.sm.springtutoadvanced.domain.Role;
import org.sm.springtutoadvanced.dto.UserDTO;
import org.sm.springtutoadvanced.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO mapToUserDTO(User user){
        UserDTO userDTO = new UserDTO();
        userDTO.setUsername(user.getUsername());
        userDTO.setRole(user.getRole().toString());
        userDTO.setVersion(user.getVersion());
        return userDTO;
    }

    public User mapToUser(UserDTO userDTO){
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setRole(Role.valueOf(userDTO.getRole()));
        return user;
    }

}
