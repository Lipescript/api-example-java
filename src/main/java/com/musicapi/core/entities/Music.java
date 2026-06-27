package com.musicapi.core.entities;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "musics")
public class Music {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private Integer duration; // em segundos

//    @ManyToMany(mappedBy = "musics")
//    private Set<Album> albums = new HashSet<>();

    public Music(String title, Integer duration) {
        this.title = title;
        this.duration = duration;
    }
}