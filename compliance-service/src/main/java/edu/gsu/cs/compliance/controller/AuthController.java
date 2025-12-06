package edu.gsu.cs.compliance.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.gsu.cs.compliance.dto.AuthRequest;
import edu.gsu.cs.compliance.dto.AuthResponse;
import edu.gsu.cs.compliance.dto.InviteInfoDto;
import edu.gsu.cs.compliance.dto.InviteRegisterDto;
import edu.gsu.cs.compliance.dto.RegisterRequest;
import edu.gsu.cs.compliance.model.InviteToken;
import edu.gsu.cs.compliance.model.User;
import edu.gsu.cs.compliance.repository.InviteTokenRepository;
import edu.gsu.cs.compliance.repository.UserRepository;
import edu.gsu.cs.compliance.security.JwtTokenProvider;
import edu.gsu.cs.compliance.service.InviteService;
import edu.gsu.cs.compliance.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    @Autowired
    private UserService userService;
    @Autowired
    private InviteService inviteService;
    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    @Autowired
    private UserRepository userRepo;
    

    @PostMapping("/register/direct")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        User u = userService.register(req);
        return ResponseEntity.ok(u.getEmail());
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestParam("invite") String token, @RequestBody InviteRegisterDto dto) {
        InviteInfoDto invite = inviteService.consumeToken(token);
        if (!invite.getEmail().equalsIgnoreCase(dto.getEmail())) {
            return ResponseEntity.badRequest().body("Email must match invite");
        }
        userService.registerWithInvite(dto, invite); // handles password hashing, role, active
        return ResponseEntity.ok("Registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        String token = jwtTokenProvider.authenticateAndCreateToken(req.getEmail(), req.getPassword());
        Optional<User> user = userRepo.findByEmail(req.getEmail());
        return ResponseEntity.ok(new AuthResponse(token, user.isPresent() ? user.get().getRole().name() : null));
    }
}
