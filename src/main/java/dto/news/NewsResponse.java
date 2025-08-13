package dto.news;

import dto.news.NewsArticleResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class NewsResponse {
    private int totalResults;
    private List<NewsArticleResponse> articles;
}
