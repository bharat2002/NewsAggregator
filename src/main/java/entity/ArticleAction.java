package entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import util.ActionType;

import java.time.LocalDateTime;

@Entity
@Table(name = "article_actions",
        indexes = {
                @Index(name = "idx_article_user", columnList = "articleId, user_id")
        }
)
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArticleAction extends BaseEntity {

    @NotBlank
    @Column(nullable = false)
    private String articleId;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)

    private User user;

    @NotNull
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    ActionType type;

    public ArticleAction(Long id, LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String articleId, ActionType type) {
        super(id, createdAt, updatedAt, createdBy);
        this.articleId = articleId;
        this.type = type;
    }

}
