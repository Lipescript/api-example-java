package com.musicapi.core.usecases;

import com.musicapi.adapter.dto.request.RegisterMusicRequest;
import com.musicapi.adapter.dto.response.MusicResponse;

public interface RegisterMusicUseCase {
    MusicResponse execute(RegisterMusicRequest request);
}
