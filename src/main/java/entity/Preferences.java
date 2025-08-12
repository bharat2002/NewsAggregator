package entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(
        name = "preferences"
)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Preferences extends BaseEntity{

    @ElementCollection
    @CollectionTable(
            name = "preference_categories",
            joinColumns = @JoinColumn(name = "preferences_id")
    )
    @Column(name = "category")
    private List<String> categories;

    @ElementCollection
    @CollectionTable(
            name = "preference_sources",
            joinColumns = @JoinColumn(name = "preferences_id")
    )
    @Column(name = "source")
    private List<String> sources;
    private String language;
    private String country;

    public Preferences(Long id, LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, List<String> categories, List<String> sources, String language, String country) {
        super(id, createdAt, updatedAt, createdBy);
        this.categories = categories;
        this.sources = sources;
        this.language = language;
        this.country = country;
    }

}
