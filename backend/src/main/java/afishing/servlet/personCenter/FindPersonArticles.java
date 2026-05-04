package afishing.servlet.personCenter;

import afishing.pojo.Article;
import afishing.service.ArticleService;
import afishing.service.impl.ArticleServiceImpl;
import com.alibaba.fastjson2.JSONObject;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/findPersonArticles")
public class FindPersonArticles extends HttpServlet {
    private final ArticleService service=new ArticleServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/json;charset=utf-8");
        String author = request.getParameter("author");
        List<Article> articles = service.findPersonArticles(author);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("articles",articles);
        response.getWriter().write(String.valueOf(jsonObject));


    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
