package afishing.servlet.PlatformIndex;

import afishing.pojo.Article;
import afishing.service.ArticleService;
import afishing.service.impl.ArticleServiceImpl;
import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import org.apache.poi.ss.usermodel.Workbook;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

@WebServlet("/exportAllExcels")
public class ExportAllExcels extends HttpServlet {
    private ArticleService service=new ArticleServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition","attachment; filename=file.xls" );
        List<Article> allArticles = service.findAllArticles();
        Workbook workbook = ExcelExportUtil.exportExcel(new ExportParams("所有文章信息", "文章信息"), Article.class, allArticles);
        OutputStream outputStream = response.getOutputStream();
        workbook.write(outputStream);
        workbook.close();
        outputStream.close();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
