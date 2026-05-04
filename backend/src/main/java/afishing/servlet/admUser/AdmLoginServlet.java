package afishing.servlet.admUser;

import afishing.service.UserService;
import afishing.service.impl.UserServiceImpl;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/admLoginServlet")
public class AdmLoginServlet extends HttpServlet {
    private UserService service=new UserServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/json;charset=utf-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        JSONObject jsonObject = new JSONObject();
        boolean flag = service.admLogin(username, password);
        PrintWriter writer = response.getWriter();
        if(flag){
            jsonObject.put("success",true);
            writer.write(jsonObject.toJSONString());
        }else{
            jsonObject.put("success",false);
            writer.write(jsonObject.toJSONString());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }


}
