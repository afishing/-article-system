package afishing.service;

import afishing.pojo.User;

import java.util.List;

public interface UserService {
    /**
     * 查询所有用户
     * @return
     */
    List<User> selectAll();

    /**
     * 管理员登录
     * @param username
     * @param password
     * @return
     */
    boolean admLogin(String username,String password);

    /**
     * 根据ID删除用户
     * @param id
     * @return
     */
    boolean UserDelete(int id);


    boolean OrdUserLogin(String username,String password);

    void UserRegister(String username,String password);

    User OneUserMsg(String username,String password);

    void updateOneUser(User user);

    int userCollect(int userId,int collectUserId);



}
