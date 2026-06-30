package com.musicapi.adapter.mapper;

import com.musicapi.adapter.dto.response.MusicResponse;
import com.musicapi.core.entities.Music;
import org.springframework.stereotype.Component;

@Component
public class MusicConversor implements MusicMapper {

    @Override
    public MusicResponse toResponse(Music music) {
        return MusicResponse.builder()
                .id(music.getId())
                .title(music.getTitle())
                .duration(music.getDuration())
                .build();
    }
}
