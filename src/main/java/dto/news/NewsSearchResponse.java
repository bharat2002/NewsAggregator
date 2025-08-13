package dto.news;

import dto.news.NewsArticleResponse;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class NewsSearchResponse {
    private String keyword;
    private List<String> appliedCategories;
    private List<String> appliedSources;
    private String language;
    private String country;
    private LocalDateTime searchedAt;
    private int totalResults;
    private List<NewsArticleResponse> articles;
}
