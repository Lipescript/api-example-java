package core.usecases;

import adapter.dto.request.RegisterMusicRequest;
import adapter.dto.response.MusicResponse;

public interface RegisterMusicUseCase {
    MusicResponse execute(RegisterMusicRequest request);
}
