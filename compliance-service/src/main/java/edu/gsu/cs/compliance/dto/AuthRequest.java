package edu.gsu.cs.compliance.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
