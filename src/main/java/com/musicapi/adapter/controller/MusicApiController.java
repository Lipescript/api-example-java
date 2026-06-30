package com.musicapi.adapter.controller;

import com.musicapi.adapter.dto.request.*;
import com.musicapi.adapter.dto.response.*;
import com.musicapi.core.usecases.GetMusicUseCase;
import com.musicapi.core.usecases.RegisterMusicUseCase;
import com.musicapi.adapter.dto.request.RegisterMusicRequest;
import com.musicapi.adapter.dto.response.MusicResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    /*
    * Endpoint pega do repositorio de musicas um som com mesmo musicId que esta sendo passado
    *
    * Resultados: 200 (OK) retornando o body da musica encontrada (id, title, duration)
    *
    * */
    @GetMapping("/musics/{musicId}")
    public MusicResponse getMusic(@PathVariable Long musicId) {
        return getMusicUseCase.execute(musicId);
    }

    @PostMapping("/register-music")
    @ResponseStatus(HttpStatus.CREATED)

    public MusicResponse registerMusic(@RequestBody @Valid RegisterMusicRequest request) {
        return registerMusicUseCase.execute(request);
    }

}
