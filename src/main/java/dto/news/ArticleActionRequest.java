package dto.news;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import util.ActionType;

@Data
public class ArticleActionRequest {

    @NotBlank(message = "Article ID cannot be blank")
    private String articleId;

    @NotNull(message = "Action type is required")
    private ActionType type; // READ or FAVORITE
}
