package com.azera.movs.userservice.adapter.out;

import com.azera.movs.userservice.application.port.out.UserRepository;
import com.azera.movs.userservice.application.port.out.UserStoragePort;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class UserStorageAdapter implements UserStoragePort {

    private final UserRepository userRepository;
}
