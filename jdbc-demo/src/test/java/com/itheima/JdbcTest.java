package com.itheima;
import com.itheima.pojo.User;
import org.junit.jupiter.api.Test;

import java.sql.*;

public class JdbcTest {
    @Test
    public void testUpdate() throws ClassNotFoundException, SQLException {
        //1.注冊驱动
        Class.forName("com.mysql.cj.jdbc.Driver");

        //2.获取数据库连接
        String url = "jdbc:mysql://localhost:3306/web01";
        String username = "root";
        String password = "Startm17";
        Connection connection = DriverManager.getConnection(url,username,password);

        //3.获取SQL语句执行对象
        Statement statement = connection.createStatement();

        //4.执行SQL语句
        int i = statement.executeUpdate("update user set age = 25 where id = 1"); //DML
        System.out.println("SQL语句执行完毕，受影响的行数：" + i);

        //5.释放资源
        statement.close();
        connection.close();
    }

    public void testSelect() {
        String URL = "jdbc:mysql://localhost:3306/web01";
        String USERNAME = "root";
        String PASSWORD = "Startm17";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            // 1. 注册驱动
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. 获取连接
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            // 3. 创建SQL语句
            String sql = "SELECT * FROM user WHERE username = ? AND password = ?"; //预编译SQL, 性能更高，防止SQL注入
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, "daqiao");
            stmt.setString(2, "123456");
            rs = stmt.executeQuery();

            // 4. 处理结果集
            while (rs.next()) {
                User user = new User(
                        // 获取数据，可以根据列名（推荐）或列索引
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("name"),
                        rs.getInt("age")
                );
                System.out.println(user);
            }
        } catch (SQLException e) {
            // 处理SQL异常
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            // 处理类未找到异常
            e.printStackTrace();
        } finally {
            // 5. 释放资源
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                    throw new RuntimeException(e);
            }
        }

    }
}
