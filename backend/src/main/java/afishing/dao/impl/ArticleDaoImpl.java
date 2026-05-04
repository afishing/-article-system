package afishing.dao.impl;

import afishing.dao.ArticleDao;
import afishing.pojo.Article;
import afishing.utils.JDBCUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class ArticleDaoImpl implements ArticleDao {
    private final QueryRunner qr = new QueryRunner();
    private final Connection conn= JDBCUtils.getConnection();
    @Override
    public List<Article> findAllArticles() {
        String sql="select*from finaltest.articles";
        List<Article> articles=null;
        try {
            articles = qr.query(conn, sql, new BeanListHandler<>(Article.class));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }

    @Override
    public List<Article> findPersonArticles(String username) {
        String sql="select*from finaltest.articles where author=?";
        List<Article> articles=null;
        try {
            articles = qr.query(conn, sql, new BeanListHandler<>(Article.class),username);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }



    @Override
    public void ArticleStore(Article article) {
        String sql="insert into finaltest.articles " +
                "(author, category, tabloid, content, tags, title) " +
                "values (?,?,?,?,?,?)";
        try {
            qr.update(conn, sql,article.getAuthor(),
                    article.getCategory(),article.getTabloid(),
                    article.getContent(),article.getTags(),article.getTitle());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int articleCollect(int userId, int articleId) {
        try {
            String sql="insert into finaltest.collects values (null,?,?)";
            int update = qr.update(conn, sql, userId, articleId);
            if(update>0){
                return 1;
            }else{
                return 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 4;

    }

    @Override
    public List<Article> findCollectArticles(int userId) {
        String sql="select*from finaltest.articles where id in(select collects.articleId from finaltest.collects where userId=?)";
        List<Article> articles=null;
        try {
            articles = qr.query(conn, sql, new BeanListHandler<>(Article.class),userId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }

    @Override
    public void articleUnCollect(int userId, int articleId) {
        String sql="delete from finaltest.collects where userId=? and articleId=?";
        try {
            qr.update(conn, sql, userId, articleId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void articleUnCollectTwo(int userId) {
        String sql="delete from finaltest.collects where userId=?";
        try {
            qr.update(conn, sql, userId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void articleEdit(Article article) {
        String sql="update finaltest.articles set title=?,tabloid=?,author=?,category=?,tags=?,content=?where id=?";
        try {
            qr.update(conn,sql,article.getTitle(),article.getTabloid(),article.getAuthor()
                    ,article.getCategory(),article.getTags(),article.getContent(),article.getId());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteArticleByName(String author) {
        String sql="delete from finaltest.articles where author=?";
        try {
            qr.update(conn, sql, author);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteArticleById(int id) {
        String sql="delete from finaltest.articles where id=?";
        try {
            qr.update(conn, sql, id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Article> findArticleById(int id) {
        String sql ="select * from finaltest.articles where id=?";
        List<Article> article=null;
        try {
            article = qr.query(conn, sql, new BeanListHandler<>(Article.class), id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return article;
    }
}
