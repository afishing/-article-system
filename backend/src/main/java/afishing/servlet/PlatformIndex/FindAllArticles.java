package afishing.servlet.PlatformIndex;

import afishing.pojo.Article;
import afishing.service.ArticleService;
import afishing.service.impl.ArticleServiceImpl;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/findAllArticles")
public class FindAllArticles extends HttpServlet {
    private ArticleService service=new ArticleServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/json;charset=utf-8");
        List<Article> allArticles = service.findAllArticles();
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("articles",allArticles);
        PrintWriter writer = response.getWriter();
        writer.write(String.valueOf(jsonObject));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
