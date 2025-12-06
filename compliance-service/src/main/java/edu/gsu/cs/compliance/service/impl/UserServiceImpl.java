package edu.gsu.cs.compliance.service.impl;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import edu.gsu.cs.compliance.dto.InviteInfoDto;
import edu.gsu.cs.compliance.dto.InviteRegisterDto;
import edu.gsu.cs.compliance.dto.RegisterRequest;
import edu.gsu.cs.compliance.model.User;
import edu.gsu.cs.compliance.model.Role;
import edu.gsu.cs.compliance.repository.UserRepository;
import edu.gsu.cs.compliance.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public User register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException("User already exists");
        }
        User user = new User();
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Role.ROLE_USER);
        // user.setRole(Role.ROLE_ADMIN);
        return userRepository.save(user);
    }

    @Override
    public User registerWithInvite(InviteRegisterDto dto, InviteInfoDto invite) {
        User user = new User();
        user.setFirstName(invite.getFirstName());
        user.setLastName(invite.getLastName());
        user.setEmail(invite.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(invite.getRole());
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public User updateUser(User user) {
        return userRepository.save(user);
    }
}
