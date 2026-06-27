package com.musicapi.core.usecases.impl;

import com.musicapi.adapter.dto.request.RegisterMusicRequest;
import com.musicapi.adapter.dto.response.MusicResponse;
import com.musicapi.adapter.mapper.MusicMapper;
import com.musicapi.adapter.repository.MusicRepository;
import com.musicapi.core.entities.Music;
import com.musicapi.core.usecases.RegisterMusicUseCase;
import org.springframework.stereotype.Service;

@Service
public class RegisterMusicUseCaseImpl implements RegisterMusicUseCase {

    private final MusicRepository musicRepository;
    private final MusicMapper musicMapper;

    public RegisterMusicUseCaseImpl(MusicRepository musicRepository, MusicMapper musicMapper) {
        this.musicRepository = musicRepository;
        this.musicMapper = musicMapper;
    }

    @Override
    public MusicResponse execute(RegisterMusicRequest request) {
        Music music = new Music(request.title(), request.duration());
        music = musicRepository.save(music);
        return musicMapper.toResponse(music);
    }
}
