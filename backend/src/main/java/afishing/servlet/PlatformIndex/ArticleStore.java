package afishing.servlet.PlatformIndex;

import afishing.pojo.Article;
import afishing.service.ArticleService;
import afishing.service.impl.ArticleServiceImpl;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/articleStore")
public class ArticleStore extends HttpServlet {
    private ArticleService service=new ArticleServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String author = request.getParameter("author");
        String category = request.getParameter("category");
        String tabloid = request.getParameter("tabloid");
        String content = request.getParameter("content");
        String tags = request.getParameter("tags");
        String title = request.getParameter("title");
        Article article = new Article(null,author, category, tabloid, content, tags, title);
        service.articleStore(article);
        response.getWriter().write("success");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
