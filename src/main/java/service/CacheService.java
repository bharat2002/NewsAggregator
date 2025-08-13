package service;

import dto.news.NewsArticleResponse;

import java.util.List;

public interface CacheService {

    void cacheArticles(String key, List<NewsArticleResponse> articles);

    List<NewsArticleResponse> getCachedArticles(String key);

    void evictCache(String key);
}
