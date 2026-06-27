package com.musicapi.adapter.dto.response;

public record MusicResponse(
        Long id,
        String title,
        Integer duration
) {
    // Builder manual para o record
    public static MusicResponseBuilder builder() {
        return new MusicResponseBuilder();
    }

    public static class MusicResponseBuilder {
        private Long id;
        private String title;
        private Integer duration;

        public MusicResponseBuilder id(Long id) { this.id = id; return this; }
        public MusicResponseBuilder title(String title) { this.title = title; return this; }
        public MusicResponseBuilder duration(Integer duration) { this.duration = duration; return this; }

        public MusicResponse build() {
            return new MusicResponse(id, title, duration);
        }
    }
}