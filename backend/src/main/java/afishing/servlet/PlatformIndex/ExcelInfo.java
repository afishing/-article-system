package afishing.servlet.PlatformIndex;

import afishing.pojo.Article;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import com.alibaba.fastjson2.JSONObject;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.*;
import java.util.List;
@MultipartConfig
@WebServlet("/excelInfo")
public class ExcelInfo extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/json;charset=utf-8");
//        response.setContentType("application/vnd.ms-excel");
//        response.setHeader("Content-disposition","attachment; filename=file.xls" );
        // 获取文件数据
        Part filePart = request.getPart("file"); // "file" 对应前端上传文件时的表单字段名


// 获取文件输入流
        InputStream fileInputStream = filePart.getInputStream();



        ImportParams params = new ImportParams();
        params.setTitleRows(1);
        params.setHeadRows(1);

        try {
            List<Article> articles = ExcelImportUtil.importExcel(fileInputStream, Article.class, params);

            Article article= articles.get(0);

            JSONObject jsonObject = new JSONObject();
            jsonObject.put("article",article);
            System.out.println(article);
            response.getWriter().write(String.valueOf(jsonObject));
        } catch (Exception e) {
            e.printStackTrace();
        }

// 关闭资源
        fileInputStream.close();
    }
}
