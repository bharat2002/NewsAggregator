package service;

import dto.news.ArticleActionRequest;
import dto.news.ArticleActionResponse;

import java.util.List;

public interface ArticleActionService {

    ArticleActionResponse markAction(ArticleActionRequest request);

    List<ArticleActionResponse> getReadArticles();

    List<ArticleActionResponse> getFavoriteArticles();
}
