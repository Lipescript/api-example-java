package adapter.mapper;

import adapter.dto.response.MusicResponse;
import core.entities.Music;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MusicMapper {
    MusicResponse toResponse(Music music);
}