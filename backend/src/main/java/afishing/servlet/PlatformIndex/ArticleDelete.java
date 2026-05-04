package afishing.servlet.PlatformIndex;

import afishing.service.ArticleService;
import afishing.service.impl.ArticleServiceImpl;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/articleDelete")
public class ArticleDelete extends HttpServlet {
    private final ArticleService service =new ArticleServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String author = request.getParameter("author");
        response.getWriter().write(author);
        service.articleDelete(author);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
