package com.azera.movs.userservice.adapter.in;

import com.azera.movs.userservice.adapter.dto.GetUserResponse;
import com.azera.movs.userservice.adapter.dto.RegisterUserRequest;
import com.azera.movs.userservice.application.port.in.UserManagementPort;
import com.azera.movs.userservice.application.service.exception.UserAlreadyExistsException;
import com.azera.movs.userservice.domain.User;

import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;


@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserManagementPort userManagementPort;


    @PostMapping("/register")
    ResponseEntity<Void> register(@RequestBody RegisterUserRequest request) {
        if(userManagementPort.userExists(request.discordId())) {
            throw new UserAlreadyExistsException(request.discordId());
        }

        User newUser = new User(
                request.discordId(),
                request.userName(),
                request.globalName(),
                request.avatar());

        userManagementPort.register(newUser);

        return ResponseEntity.created(URI.create("/users/" + newUser.getId())).build();
    }

    //getUser
    @GetMapping("/users/{id}")
    ResponseEntity<GetUserResponse> getUser(@PathVariable UUID uuid) {
        User user = userManagementPort.findById(uuid);
        return ResponseEntity.status(HttpStatus.OK).body(new GetUserResponse(
                uuid,
                user.getDiscordId(),
                user.getUserName(),
                user.getGlobalName(),
                user.getAvatar()
        ));
    }

    //getAllUsers
    @GetMapping("/users/all")
    ResponseEntity<> getAllUsers() {
        List<User> allUsers = userManagementPort.getAll();
    }

    //deleteUser

    //getCreatedAt

    //updateUser(username or globalName)
}
