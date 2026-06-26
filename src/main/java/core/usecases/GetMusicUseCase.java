package core.usecases;

import adapter.dto.response.MusicResponse;

public interface GetMusicUseCase {
    MusicResponse execute(Long musicId);
}