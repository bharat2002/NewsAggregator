package entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "news_cache")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewsCache extends BaseEntity {

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private String source;

    @Column(nullable = false)
    private String language;

    @Column(nullable = false)
    private String country;

    @Lob
    @Column(nullable = false)
    private String articlesJson; // Store raw JSON from API for flexibility

    @Column(nullable = false)
    private LocalDateTime fetchedAt;
}
