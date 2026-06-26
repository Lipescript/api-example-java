package core.usecases.impl;

import adapter.dto.request.RegisterMusicRequest;
import adapter.dto.response.MusicResponse;
import adapter.mapper.MusicMapper;
import adapter.repository.MusicRepository;
import core.entities.Music;
import core.usecases.RegisterMusicUseCase;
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
        Music music = Music.builder()
                .title(request.title())
                .duration(request.duration())
                .build();
        music = musicRepository.save(music);
        return musicMapper.toResponse(music);
    }
}
