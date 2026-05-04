package afishing.servlet.PlatformIndex;

import afishing.service.ArticleService;
import afishing.service.impl.ArticleServiceImpl;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/articleUnCollect")
public class ArticleUnCollect extends HttpServlet {
    private final ArticleService service=new ArticleServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userId = request.getParameter("userId");
        String articleId = request.getParameter("articleId");
        service.articleUnCollect(Integer.parseInt(userId),Integer.parseInt(articleId));

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
