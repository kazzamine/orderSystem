package org.sm.springtutoadvanced.service;

import org.sm.springtutoadvanced.dto.UserDTO;
import org.sm.springtutoadvanced.mapper.UserMapper;
import org.sm.springtutoadvanced.model.User;
import org.sm.springtutoadvanced.repository.UserRepository;
import org.sm.springtutoadvanced.security.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User addUser(UserDTO userDTO,String password) {
        if(userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
            throw new IllegalArgumentException("User already exists");
        }
        User user =userMapper.mapToUser(userDTO);
        user.setPassword(passwordEncoder.encode(password));
        return userRepository.save(user);
    }
}
