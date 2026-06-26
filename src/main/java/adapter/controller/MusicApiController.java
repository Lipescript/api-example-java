package adapter.controller;

import adapter.dto.request.*;
import adapter.dto.response.*;
import core.usecases.*;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/music-api-v1")
public class MusicApiController {

    private final RegisterMusicUseCase registerMusicUseCase;
    private final GetMusicUseCase getMusicUseCase;

    public MusicApiController(RegisterMusicUseCase registerMusicUseCase,
                              GetMusicUseCase getMusicUseCase) {
        this.registerMusicUseCase = registerMusicUseCase;
        this.getMusicUseCase = getMusicUseCase;
    }

    @GetMapping("/musics/{musicId}")
    public MusicResponse getMusic(@PathVariable Long musicId) {
        log.info("teste");
        return getMusicUseCase.execute(musicId);
    }

    @PostMapping("/register-music")
    @ResponseStatus(HttpStatus.CREATED)

    public MusicResponse registerMusic(@RequestBody @Valid RegisterMusicRequest request) {
        log.info("teste");
        return registerMusicUseCase.execute(request);
    }

}
