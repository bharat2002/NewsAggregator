package dto.news;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class NewsArticleResponse {
    private String id;
    private String title;
    private String description;
    private String url;
    private String source;
    private String author;
    private LocalDateTime publishedAt;
    private String imageUrl;
}
