package edu.gsu.cs.compliance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.gsu.cs.compliance.dto.InviteInfoDto;
import edu.gsu.cs.compliance.dto.InviteRequestDto;
import edu.gsu.cs.compliance.model.InviteToken;
import edu.gsu.cs.compliance.service.InviteService;


@RestController
@RequestMapping("/api/invite")
@CrossOrigin(origins = "*")
public class InviteController {
    @Autowired
    private InviteService inviteService;

    @PostMapping
    public ResponseEntity<?> createInvite(@RequestBody InviteRequestDto dto) {
        return ResponseEntity.ok(inviteService.createInvite(dto));
    }

    @GetMapping("/validate")
    public ResponseEntity<?> validateInvite(@RequestParam String token) {
        return inviteService.validateToken(token)
        .map(this::convertToDTO)
        .map (dto -> new ResponseEntity<>(dto, HttpStatus.OK))
        .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    private InviteInfoDto convertToDTO(InviteToken t) {
        return new InviteInfoDto(t.getEmail(), t.getFirstName(), t.getLastName(), t.getRole());
    }
}
