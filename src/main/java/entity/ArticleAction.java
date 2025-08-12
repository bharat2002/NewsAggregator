package entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import util.ActionType;

import java.time.LocalDateTime;

@Entity
@Table(name = "article_actions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArticleAction extends BaseEntity {

    @NotBlank
    @Column(nullable = false)
    private String articleId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotBlank
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    ActionType type;

    public ArticleAction(Long id, LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String articleId, ActionType type) {
        super(id, createdAt, updatedAt, createdBy);
        this.articleId = articleId;
        this.type = type;
    }

}
