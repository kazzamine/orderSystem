package org.sm.springtutoadvanced.controller;

import org.sm.springtutoadvanced.dto.UserDTO;
import org.sm.springtutoadvanced.mapper.UserMapper;
import org.sm.springtutoadvanced.model.User;
import org.sm.springtutoadvanced.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import org.sm.springtutoadvanced.security.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private AuthenticationManager authenticationManager;
    private JwtService jwtService;

    @Autowired
    private UserService userService;
    @Autowired
    private UserMapper userMapper;

    @RequestMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
            return jwtService.generateToken(username);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDTO userDTO) {
        String password = userDTO.getPassword();
        User user =userService.addUser(userDTO,password);
        if(user == null) {
            return ResponseEntity.badRequest().body("Failed to create user");
        }
        return new ResponseEntity<>(userMapper.mapToUserDTO(user), HttpStatus.CREATED);
    }
}
