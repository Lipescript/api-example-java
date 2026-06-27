package com.musicapi.core.usecases;

import com.musicapi.adapter.dto.response.MusicResponse;

public interface GetMusicUseCase {
    MusicResponse execute(Long musicId);
}