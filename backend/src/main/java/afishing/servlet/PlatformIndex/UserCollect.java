package afishing.servlet.PlatformIndex;

import afishing.service.UserService;
import afishing.service.impl.UserServiceImpl;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/userCollect")
public class UserCollect extends HttpServlet {
    private final UserService service=new UserServiceImpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userId = request.getParameter("userId");
        String collectUserId = request.getParameter("collectUserId");
        int i = service.userCollect(Integer.parseInt(userId), Integer.parseInt(collectUserId));
        PrintWriter writer = response.getWriter();
        if(i>0){
            writer.write("true");
        }else{
            writer.write("false");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
