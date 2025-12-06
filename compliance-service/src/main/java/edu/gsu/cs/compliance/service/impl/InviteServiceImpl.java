package edu.gsu.cs.compliance.service.impl;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import edu.gsu.cs.compliance.dto.InviteInfoDto;
import edu.gsu.cs.compliance.dto.InviteRequestDto;
import edu.gsu.cs.compliance.model.InviteToken;
import edu.gsu.cs.compliance.repository.InviteTokenRepository;
import edu.gsu.cs.compliance.service.EmailService;
import edu.gsu.cs.compliance.service.InviteService;

@Service
public class InviteServiceImpl implements InviteService {
    @Autowired private InviteTokenRepository tokenRepo;
    // @Value("${app.invite.expiration-hours:72}") private long expirationHours;
    @Value("${invite.expiration-hours:1}") private long expirationHours;
    @Autowired private EmailService emailService;

    @Override
    public String createInvite(InviteRequestDto dto) {
        String token = UUID.randomUUID().toString();
        InviteToken it = new InviteToken();
        it.setToken(token);
        it.setEmail(dto.getEmail());
        it.setFirstName(dto.getFirstName());
        it.setLastName(dto.getLastName());
        it.setRole(dto.getRole());
        it.setExpiresAt(Instant.now().plus(Duration.ofHours(expirationHours)));
        tokenRepo.save(it);

        String link = "http://localhost:3000/register?invite=" + token; // frontend registration link
        emailService.sendInviteEmail(dto, link);

        return token;
    }

    @Override
    public Optional<InviteToken> validateToken(String token) {
        return tokenRepo.findById(token)
                .filter(t->!t.isUsed())
                .filter(t->t.getExpiresAt().isAfter(Instant.now()));
    }

    @Override
    public InviteInfoDto consumeToken(String token) {
        InviteToken t = tokenRepo.findById(token).orElseThrow(() -> new RuntimeException("Invalid token"));
        if(t.isUsed() || t.getExpiresAt().isBefore(Instant.now())) throw new RuntimeException("Token invalid/expired");
        t.setUsed(true);
        tokenRepo.save(t);
        InviteInfoDto dto = new InviteInfoDto(t.getEmail(), t.getFirstName(), t.getLastName(), t.getRole());
        return dto;
    }
}

