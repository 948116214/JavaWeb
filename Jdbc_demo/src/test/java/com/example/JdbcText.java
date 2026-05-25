package com.example;

import com.example.pojo.User;
import org.junit.jupiter.api.Test;

import java.sql.*;

public class JdbcText {
    @Test
    public void testUpdate() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");

        String url="jdbc:mysql://localhost:3306/itcast";
        String username="root";
        String password="shuai521";
        Connection connection= DriverManager.getConnection(url,username, password);

        Statement statement=connection.createStatement();

        int i=statement.executeUpdate("update user set age=18 where id=1");
        System.out.println("SQL执行完毕影响的记录数为"+i);

        connection.close();
        statement.close();
    }


    @Test
    public void testSelect() throws ClassNotFoundException, SQLException {
        // 数据库配置（改成你自己的）
        final String URL = "jdbc:mysql://localhost:3306/itcast?useSSL=false";
        final String USER = "root";
        final String PASSWORD = "shuai521";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

            try {
                // 1. 加载驱动（MySQL5.7）
                Class.forName("com.mysql.jdbc.Driver");
                // 2. 获取连接
                conn = DriverManager.getConnection(URL, USER, PASSWORD);

                // 3. 编写SQL语句
                String sql = "select id, username, password, name, age from user where username = ? and password = ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, "daqiao");
                pstmt.setString(2, "123456");

                // 4. 执行查询
                rs = pstmt.executeQuery();

                // 5. 封装到User对象并输出
                while (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setName(rs.getString("name"));
                    user.setAge(rs.getInt("age"));

                    // 输出到控制台
                    System.out.println("查询到的用户信息：" + user);
                }

            } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
            } finally {
                // 6. 关闭资源（逆序关闭）
                try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
                try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
                try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }