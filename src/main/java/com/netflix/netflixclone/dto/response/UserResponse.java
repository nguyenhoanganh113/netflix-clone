package com.netflix.netflixclone.dto.response;

import java.time.Instant;
import java.util.Set;

public record UserResponse(

        Long id,
        String email,
        String fullName,
        boolean active,
        boolean emailVerified,
        Set<String> roles,
        Set<String> permissions,
        Instant createdAt,
        Instant lastModifiedAt
) {
}
