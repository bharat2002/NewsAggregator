package repository;

import entity.ArticleAction;
import entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import util.ActionType;

import java.util.List;

public interface ArticleActionRepository extends JpaRepository<ArticleAction, Long> {

    List<ArticleAction> findByUserAndType(User user, ActionType type);

    boolean existsByUserAndArticleIdAndType(User user, String articleId, ActionType type);
}
