package afishing.dao;

import afishing.pojo.Article;

import java.util.List;

public interface ArticleDao {
    List<Article> findAllArticles();

    List<Article> findPersonArticles(String username);

    int articleCollect(int userId,int articleId);

    void ArticleStore(Article article);

    List<Article> findCollectArticles(int userId);

    void articleUnCollect(int userId,int articleId);

    void articleUnCollectTwo(int userId);

    void articleEdit(Article article);

    void deleteArticleByName(String author);

    void deleteArticleById(int id);

    List<Article> findArticleById(int id);



}
