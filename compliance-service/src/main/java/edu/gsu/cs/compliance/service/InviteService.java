package edu.gsu.cs.compliance.service;

import java.util.Optional;

import edu.gsu.cs.compliance.dto.InviteInfoDto;
import edu.gsu.cs.compliance.dto.InviteRequestDto;
import edu.gsu.cs.compliance.model.InviteToken;

public interface InviteService {
    String createInvite(InviteRequestDto dto); // returns token
    Optional<InviteToken> validateToken(String token);
    InviteInfoDto consumeToken(String token); // mark used and return details
}
