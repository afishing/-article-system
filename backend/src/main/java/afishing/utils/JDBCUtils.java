package afishing.utils;

import com.alibaba.druid.pool.DruidDataSource;
import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class JDBCUtils {
    public static Connection connection=null;
    public static DruidDataSource dataSource=null;
    private JDBCUtils(){}

    //静态代码块，用于初始化
    static{
        try {
            dataSource=new DruidDataSource();
            dataSource.setUsername("root");
            dataSource.setPassword("wsp0222.");
            dataSource.setUrl("jdbc:mysql:///finalTest");
            dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
            dataSource.setInitialSize(8);
            dataSource.setMaxActive(100);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 获取连接对象
     * @return
     */
    public static Connection getConnection(){
        try {
            connection=dataSource.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }

    /**
     * 关闭资源
     * @param connection
     * @param statement
     * @param resultSet
     * @throws SQLException
     */
    public static void close(Connection connection, Statement statement, ResultSet resultSet) throws SQLException {

        if (resultSet != null){
            resultSet.close();
        }
        if (statement != null){
            statement.close();
        }
        if (connection != null){
            connection.close();
        }
    }

    public static void close(Connection connection, Statement statement)throws SQLException{
        close(connection,statement,null);
    }


}
