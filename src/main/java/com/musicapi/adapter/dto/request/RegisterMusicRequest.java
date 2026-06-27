package com.musicapi.adapter.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RegisterMusicRequest(
        @NotBlank String title,
        Integer duration
) {}
