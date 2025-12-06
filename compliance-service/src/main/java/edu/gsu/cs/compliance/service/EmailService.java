package edu.gsu.cs.compliance.service;

import edu.gsu.cs.compliance.dto.InviteRequestDto;

public interface EmailService {

    String sendInviteEmail(InviteRequestDto dto, String registrUrl);

    String sendMimeMail(String email);
}