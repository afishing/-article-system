package afishing.service;

import afishing.pojo.Article;

import java.util.List;

public interface ArticleService {
    List<Article> findAllArticles();

    List<Article> findPersonArticles(String username);

    int articleCollect(int userId,int articleId);

    void articleStore(Article article);

    List<Article> findCollectArticles(int userId);

    void articleUnCollect(int userId,int articleId);

    void articleUnCollectTwo(int userId);

    void articleEdit(Article article);

    void articleDelete(String author);

    void articleDeleteTwo(int id);

    List<Article> findArticle(int id);
}
