package afishing.service.impl;

import afishing.dao.UserDao;
import afishing.dao.impl.UserDaoImpl;
import afishing.pojo.Adm;
import afishing.pojo.User;
import afishing.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserDao userDao=new UserDaoImpl();
    @Override
    public List<User> selectAll() {
        return userDao.selectOrdUsers();
    }

    @Override
    public boolean admLogin(String username,String password) {
        Adm admUser = userDao.findAdmUser(username, password);
        if(admUser!=null){
            return true;
        }else {
            return false;
        }
    }

    @Override
    public boolean UserDelete(int id) {
        return userDao.ordUserDeleteById(id);
    }


    @Override
    public boolean OrdUserLogin(String username, String password) {
        User admUser = userDao.findOrdUser(username, password);
        if(admUser!=null){
            return true;
        }else {
            return false;
        }
    }

    @Override
    public void UserRegister(String username, String password) {
        userDao.UserRegister(username,password);
    }

    @Override
    public User OneUserMsg(String username, String password) {
        return userDao.OneUserMsg(username,password);
    }

    @Override
    public void updateOneUser(User user) {
        userDao.updateOneUser(user);
    }

    @Override
    public int userCollect(int userId, int collectUserId) {
        return userDao.UserCollect(userId,collectUserId);
    }
}
