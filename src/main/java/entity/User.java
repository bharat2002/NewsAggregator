package entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import controller.ArcticleActionController;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Cascade;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(
        name = "Users",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "username", name = "CKDuplicateUser"),
                @UniqueConstraint(columnNames = "email", name = "CKDuplicateEmail")
        }
)
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)@NoArgsConstructor
public class User extends BaseEntity{

    @Column(nullable = false,updatable = false,unique = true)
    @NotBlank
    @Size(min = 5, max = 30)
    private String username;

    @Column(nullable = false)
    @NotBlank
    private String password;

    @Column(nullable = false, unique = true)
    @NotBlank
    @Email
    private String email;

    @Column(nullable = false)
    private String roles = "ROLE_USER";

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "preferences_id", referencedColumnName = "id")
    private Preferences preferences;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY,orphanRemoval = true)
    private List<ArticleAction> articleActionList;

    public User(Long id, LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String username, String password, Preferences preferences, List<ArticleAction> articleActionList) {
        super(id, createdAt, updatedAt, createdBy);
        this.username = username;
        this.password = password;
        this.preferences = preferences;
        this.articleActionList = articleActionList != null ? articleActionList : new ArrayList<>();
    }

    public User(String username, String password, Preferences preferences, List<ArticleAction> articleActionList) {
        this.username = username;
        this.password = password;
        this.preferences = preferences;
        this.articleActionList = articleActionList;
    }

    public void addArticleAction(ArticleAction action) {
        articleActionList.add(action);
        action.setUser(this);
    }

}
