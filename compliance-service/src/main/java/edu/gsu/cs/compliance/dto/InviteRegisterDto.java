package edu.gsu.cs.compliance.dto;

import edu.gsu.cs.compliance.model.Role;
import lombok.Data;

@Data
public class InviteRegisterDto {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Role role;
}
