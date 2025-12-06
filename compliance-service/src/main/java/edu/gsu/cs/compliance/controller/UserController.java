package edu.gsu.cs.compliance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.gsu.cs.compliance.dto.RegisterRequest;
import edu.gsu.cs.compliance.model.User;
import edu.gsu.cs.compliance.service.UserService;
import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> userList() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PutMapping()
    public ResponseEntity<?> editUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(user));
    }

    // @PutMapping("/{id}")
    // public ResponseEntity<?> editUser(@PathVariable Long id) {
    //     return ResponseEntity.ok(userService.getUser(id));
    // }
}
