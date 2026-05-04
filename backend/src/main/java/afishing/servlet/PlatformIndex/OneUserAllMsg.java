package afishing.servlet.PlatformIndex;

import afishing.pojo.User;
import afishing.service.UserService;
import afishing.service.impl.UserServiceImpl;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/oneUserAllMsg")
public class OneUserAllMsg extends HttpServlet {
    private final UserService userService=new UserServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/json;charset=utf-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        User user = userService.OneUserMsg(username, password);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("user",user);
        response.getWriter().write(String.valueOf(jsonObject));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
