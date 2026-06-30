package com.musicapi.core.usecases.impl;

import com.musicapi.adapter.dto.response.MusicResponse;
import com.musicapi.core.usecases.GetMusicUseCase;
import org.springframework.stereotype.Service;

@Service
public class GetMusicUseCaseImpl implements GetMusicUseCase {

    public GetMusicUseCaseImpl() {}

    //TODO implementar
    @Override
    public MusicResponse execute(Long musicId) {
        return null;
    }
}
