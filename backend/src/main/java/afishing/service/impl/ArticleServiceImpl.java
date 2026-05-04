package afishing.service.impl;

import afishing.dao.ArticleDao;
import afishing.dao.impl.ArticleDaoImpl;
import afishing.pojo.Article;
import afishing.service.ArticleService;

import java.util.List;

public class ArticleServiceImpl implements ArticleService {
    private final ArticleDao dao=new ArticleDaoImpl();
    @Override
    public List<Article> findAllArticles() {
        return dao.findAllArticles();
    }

    @Override
    public List<Article> findPersonArticles(String username) {
        return dao.findPersonArticles(username);
    }

    @Override
    public int articleCollect(int userId, int articleId) {
        return dao.articleCollect(userId, articleId);
    }

    @Override
    public void articleStore(Article article) {
        dao.ArticleStore(article);
    }

    @Override
    public List<Article> findCollectArticles(int userId) {
        return dao.findCollectArticles(userId);
    }

    @Override
    public void articleUnCollect(int userId, int articleId) {
        dao.articleUnCollect(userId,articleId);
    }

    @Override
    public void articleUnCollectTwo(int userId) {
        dao.articleUnCollectTwo(userId);
    }

    @Override
    public void articleEdit(Article article) {
        dao.articleEdit(article);
    }

    @Override
    public void articleDelete(String author) {
        dao.deleteArticleByName(author);
    }

    @Override
    public void articleDeleteTwo(int id) {
        dao.deleteArticleById(id);
    }

    @Override
    public List<Article> findArticle(int id) {
        return dao.findArticleById(id);
    }
}
