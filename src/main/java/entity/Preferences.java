package entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "preferences")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Preferences extends BaseEntity {

    @ElementCollection
    @CollectionTable(
            name = "preference_categories",
            joinColumns = @JoinColumn(name = "preferences_id")
    )
    @Column(name = "category", length = 50)
    private List<String> categories = new ArrayList<>();

    @ElementCollection
    @CollectionTable(
            name = "preference_sources",
            joinColumns = @JoinColumn(name = "preferences_id")
    )
    @Column(name = "source", length = 50)
    private List<String> sources = new ArrayList<>();

    @Column(length = 10)
    private String language;

    @Column(length = 50)
    private String country;

    public Preferences(Long id, LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy,
                       List<String> categories, List<String> sources, String language, String country) {
        super(id, createdAt, updatedAt, createdBy);
        this.categories = categories != null ? categories : new ArrayList<>();
        this.sources = sources != null ? sources : new ArrayList<>();
        this.language = language;
        this.country = country;
    }
}
