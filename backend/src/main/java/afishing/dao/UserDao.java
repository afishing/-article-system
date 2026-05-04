package afishing.dao;



import afishing.pojo.Adm;
import afishing.pojo.User;

import java.util.List;

public interface UserDao {
    boolean ordUserAdd(User user);

    boolean ordUserDeleteById(int id);

    boolean ordUserUpdate(User user);

    User selectOrdUserById(int id);

    List<User> selectOrdUsers();

    User OneUserMsg(String username,String password);


    List<User> selectAdmUsers();

    Adm findAdmUser(String username, String password);

    User findOrdUser(String username,String password);

    void UserRegister(String username,String password);

    void updateOneUser(User user);

    int UserCollect(int userId,int collectUserId);





}
