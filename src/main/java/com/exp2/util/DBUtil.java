package com.exp2.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * 数据库工具类。
 *
 * 改进点：
 * 1. 连接参数从 db.properties 读取，不再硬编码账号密码（避免密码泄露到源码/仓库）。
 * 2. 使用 DriverManager 获取连接（教学项目足够）；生产环境建议替换为连接池（HikariCP / Druid）。
 * 3. 保留 close(...) 兼容旧代码，但新代码请优先使用 try-with-resources。
 */
public class DBUtil {

    private static final String URL;
    private static final String USER;
    private static final String PASS;

    static {
        // 1. 加载驱动
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("MySQL 驱动加载失败: " + e.getMessage());
        }

        // 2. 从 classpath 下的 db.properties 读取连接配置
        Properties props = new Properties();
        try (InputStream in = DBUtil.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new IllegalStateException("未找到 db.properties，请放在 src/main/resources 下");
            }
            props.load(in);
        } catch (IOException e) {
            throw new ExceptionInInitializerError("读取 db.properties 失败: " + e.getMessage());
        }

        URL = props.getProperty("jdbc.url");
        USER = props.getProperty("jdbc.username");
        PASS = props.getProperty("jdbc.password");

        if (URL == null || USER == null || PASS == null) {
            throw new IllegalStateException("db.properties 缺少 jdbc.url / jdbc.username / jdbc.password");
        }
    }

    private DBUtil() {
        // 工具类禁止实例化
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /**
     * 兼容旧代码的手动关闭方法。新代码请使用 try-with-resources。
     */
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        if (rs != null) { try { rs.close(); } catch (SQLException ignored) { } }
        if (stmt != null) { try { stmt.close(); } catch (SQLException ignored) { } }
        if (conn != null) { try { conn.close(); } catch (SQLException ignored) { } }
    }
}
