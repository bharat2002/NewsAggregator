package dto.news;

import lombok.Builder;
import lombok.Data;
import util.ActionType;

import java.time.LocalDateTime;

@Data
@Builder
public class ArticleActionResponse {
    private String articleId;
    private ActionType type;
    private LocalDateTime actionAt;
}
