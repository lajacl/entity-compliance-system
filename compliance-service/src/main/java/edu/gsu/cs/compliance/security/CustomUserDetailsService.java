package edu.gsu.cs.compliance.security;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import edu.gsu.cs.compliance.model.Role;
import edu.gsu.cs.compliance.model.User;
import edu.gsu.cs.compliance.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User u = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        List<Role> roles = List.of(u.getRole());
        return new org.springframework.security.core.userdetails.User(
                u.getEmail(),
                u.getPassword(),
                roles.stream().map(r -> new SimpleGrantedAuthority(r.name())).collect(Collectors.toList())
        );
    }
}
