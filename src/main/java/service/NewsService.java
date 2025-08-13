// service/NewsService.java
package service;

import dto.news.NewsResponse;
import dto.news.NewsSearchResponse;

public interface NewsService {
    NewsResponse getNewsForCurrentUser();
    NewsSearchResponse searchNews(String keyword);
}
