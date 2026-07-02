package com.netflix.netflixclone.dto.response;

public record LoginResponse(
        String accessToken,
        String refreshToken
) {
}
