package com.azera.movs.userservice.adapter.in;

import com.azera.movs.userservice.adapter.dto.GetUserResponse;
import com.azera.movs.userservice.adapter.dto.RegisterUserRequest;
import com.azera.movs.userservice.application.port.in.UserManagementPort;
import com.azera.movs.userservice.domain.User;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;


@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserManagementPort userManagementPort;

    @PostMapping("/register")
    ResponseEntity<Void> register(@RequestBody RegisterUserRequest request) {
        User user = userManagementPort.register(request.discordId(), request.local());
        return ResponseEntity.created(URI.create("/users/" + user.getId())).build();
    }


    @GetMapping("/{uuid}")
    ResponseEntity<GetUserResponse> getUserById(@PathVariable UUID uuid) {
        User user = userManagementPort.findById(uuid);
        return ResponseEntity.status(HttpStatus.OK).body(new GetUserResponse(
                uuid,
                user.getDiscordId(),
                user.getCreatedAt()
        ));
    }

    @GetMapping("/{id}")
    ResponseEntity<GetUserResponse> getUserByDiscordId(@PathVariable String id) {
        User user = userManagementPort.findByDiscordId(id);
        return ResponseEntity.status(HttpStatus.OK).body(new GetUserResponse(
                user.getId(),
                user.getDiscordId(),
                user.getCreatedAt()
        ));
    }


    @DeleteMapping("/{uuid}")
    ResponseEntity<Void> deleteUser(@PathVariable UUID uuid) {
        userManagementPort.deleteUser(uuid);
        return ResponseEntity.noContent().build();
    }
}
