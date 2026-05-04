package afishing.dao.impl;

import afishing.dao.UserDao;
import afishing.pojo.Adm;
import afishing.pojo.User;
import afishing.utils.JDBCUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class UserDaoImpl implements UserDao {
    private QueryRunner qr = new QueryRunner();
    private Connection conn= JDBCUtils.getConnection();

    @Override
    public boolean ordUserAdd(User user) {
        return false;
    }

    @Override
    public boolean ordUserDeleteById(int id) {
        String sql="delete from finaltest.user where id=?";
        try {
            int f = qr.update(conn, sql, id);
            if(f>0){
                return true;
            }else{
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean ordUserUpdate(User user) {
        return false;
    }

    @Override
    public User selectOrdUserById(int id) {
        return null;
    }

    @Override
    public List<User> selectOrdUsers() {
        String sql="select id,username,password, nickName from finaltest.user";
        try {
            List<User> list = qr.query(conn, sql, new BeanListHandler<>(User.class));
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }



    @Override
    public List<User> selectAdmUsers() {
        return null;
    }

    @Override
    public Adm findAdmUser(String username, String password) {
        String sql="select*from finaltest.adm where username=? and password=?";
        Adm user = null;
        try {
            user = qr.query(conn, sql, new BeanHandler<>(Adm.class), username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public User findOrdUser(String username, String password) {
        String sql="select*from finaltest.user where username=? and password=?";
        User user = null;
        try {
            user = qr.query(conn, sql, new BeanHandler<>(User.class), username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public void UserRegister(String username, String password) {
        String sql="insert into finaltest.user(id,username,password,nickName) values (null,?,?,null)";
        try {
            int update = qr.update(conn, sql, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public User OneUserMsg(String username, String password) {
        String sql="select *from finaltest.user where username=?and password=?";
        User user = new User();
        try {
            user = qr.query(conn, sql, new BeanHandler<>(User.class), username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public void updateOneUser(User user) {
        String sql="update finaltest.user set username=?,password=?,nickName=?,sex=?,selfTabloid=?,area=?where id=?";
        try {
            int update = qr.update(conn, sql, user.getUsername(), user.getPassword(), user.getNickName(), user.getSex(), user.getSelfTabloid(), user.getArea(),user.getId());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int UserCollect(int userId, int collectUserId) {
        String sql="insert into finaltest.usercollects values (null,?,?)";
        try {
            int update = qr.update(conn, sql, userId, collectUserId);
            if(update>0){
                return 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
        return 0;
    }
}
