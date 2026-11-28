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
 * 1. 连接参数优先从环境变量读取（JDBC_URL / JDBC_USERNAME / JDBC_PASSWORD），
 *    读不到再回退到 classpath 下的 db.properties。
 *    这样在 Docker / 容器环境中可以通过环境变量注入密码，避免密码进入镜像或仓库。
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

        // 2. 从 classpath 下的 db.properties 读取连接配置（作为默认值兜底）
        Properties props = new Properties();
        try (InputStream in = DBUtil.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            throw new ExceptionInInitializerError("读取 db.properties 失败: " + e.getMessage());
        }

        // 3. 环境变量优先，未设置时回退到 db.properties
        URL = firstNonBlank(System.getenv("JDBC_URL"), props.getProperty("jdbc.url"));
        USER = firstNonBlank(System.getenv("JDBC_USERNAME"), props.getProperty("jdbc.username"));
        PASS = firstNonBlank(System.getenv("JDBC_PASSWORD"), props.getProperty("jdbc.password"));

        if (URL == null || USER == null || PASS == null) {
            throw new IllegalStateException(
                    "缺少数据库连接配置：请设置环境变量 JDBC_URL/JDBC_USERNAME/JDBC_PASSWORD，"
                            + "或在 db.properties 中配置 jdbc.url / jdbc.username / jdbc.password");
        }
    }

    /**
     * 返回第一个非空白字符串；都为空白时返回 null。
     */
    private static String firstNonBlank(String first, String second) {
        if (first != null && !first.trim().isEmpty()) {
            return first.trim();
        }
        if (second != null && !second.trim().isEmpty()) {
            return second.trim();
        }
        return null;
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
