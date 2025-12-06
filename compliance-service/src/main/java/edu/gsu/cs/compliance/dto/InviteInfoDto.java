package edu.gsu.cs.compliance.dto;

import edu.gsu.cs.compliance.model.Role;
import lombok.Data;

@Data
public class InviteInfoDto {
    public InviteInfoDto(String email, String firstName, String lastName, Role role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role;
    }
    private String firstName;
    private String lastName;
    private String email;
    private Role role;
}
