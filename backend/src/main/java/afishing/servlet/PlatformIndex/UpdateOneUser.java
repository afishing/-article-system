package afishing.servlet.PlatformIndex;

import afishing.pojo.User;
import afishing.service.UserService;
import afishing.service.impl.UserServiceImpl;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/updateOneUser")
public class UpdateOneUser extends HttpServlet {
    private UserService service=new UserServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String nickName = request.getParameter("nickName");
        String sex = request.getParameter("sex");
        String selfTabloid = request.getParameter("selfTabloid");
        String area = request.getParameter("area");
        String id = request.getParameter("id");
        String collects = request.getParameter("collects");
        User user = new User(Integer.parseInt(id),username, password, nickName, sex, selfTabloid, area,collects);
        service.updateOneUser(user);
        response.getWriter().write("success");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
