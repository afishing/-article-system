package afishing.servlet.PlatformIndex;

import afishing.service.ArticleService;
import afishing.service.impl.ArticleServiceImpl;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/collectArticle")
public class ArticleCollect extends HttpServlet {
    private ArticleService service=new ArticleServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userId = request.getParameter("userId");
        String articleId = request.getParameter("articleId");
        int i = service.articleCollect(Integer.parseInt(userId), Integer.parseInt(articleId));
        PrintWriter writer = response.getWriter();
        if(i>0){
            writer.write("true");
        }else{
            writer.write("false");
        }
        //RESTful

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
