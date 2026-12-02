package com.azera.movs.exercise_05.adapter.controller.in.dto;

import java.time.Instant;
import java.util.UUID;

public record UserDeletedEvent(
        UUID userId,
        Instant time
) {}
