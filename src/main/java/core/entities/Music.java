package core.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "musics")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Music {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private Integer duration; // em segundos

    @ManyToMany(mappedBy = "musics")
    private Set<Album> albums = new HashSet<>();
}