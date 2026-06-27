package com.musicapi.adapter.mapper;

import com.musicapi.adapter.dto.response.MusicResponse;
import com.musicapi.core.entities.Music;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MusicMapper {
    MusicResponse toResponse(Music music);
}