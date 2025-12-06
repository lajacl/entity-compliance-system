package edu.gsu.cs.compliance.service;

import java.util.List;
import java.util.Optional;

import edu.gsu.cs.compliance.dto.InviteInfoDto;
import edu.gsu.cs.compliance.dto.InviteRegisterDto;
import edu.gsu.cs.compliance.dto.RegisterRequest;
import edu.gsu.cs.compliance.model.User;

public interface UserService {
    User register(RegisterRequest req);

    User registerWithInvite(InviteRegisterDto dto, InviteInfoDto invite);

    List<User> getAllUsers();

    Optional<User> getUser(Long id);

    User updateUser(User user);
}
