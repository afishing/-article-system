package afishing.servlet.PlatformIndex;

import afishing.pojo.User;
import afishing.service.UserService;
import afishing.service.impl.UserServiceImpl;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ordUserLoginServlet")
public class OrdUserLoginServlet extends HttpServlet {
    private final UserService userService=new UserServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
//        System.out.println(username+"\n"+password);
        JSONObject jsonObject = new JSONObject();
        PrintWriter writer = response.getWriter();
        boolean flag = userService.OrdUserLogin(username, password);
        if(flag){
            jsonObject.put("success",true);
            User user = userService.OneUserMsg(username, password);
            jsonObject.put("user",user);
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
