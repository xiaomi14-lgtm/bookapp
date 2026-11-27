package com.exp2.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 测试用 Servlet，映射到 /api/test。
 * <p>
 * 本项目基于 Tomcat 9 + Servlet 4.0（javax.servlet 命名空间），
 * 因此这里使用 javax.servlet.* 包，与项目现有依赖保持一致。
 * 若升级到 Tomcat 10+ / Servlet 5.0+，只需把 javax.servlet 改为 jakarta.servlet。
 */
@WebServlet(name = "TestServlet", urlPatterns = "/api/test")
public class TestServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        handle(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        handle(req, resp);
    }

    private void handle(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 设置请求/响应编码，避免中文乱码
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/plain;charset=UTF-8");

        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try (PrintWriter out = resp.getWriter()) {
            out.println("Hello, this is /api/test from TestServlet!");
            out.println("你好，这是来自 /api/test 的测试响应。");
            out.println("请求方法: " + req.getMethod());
            out.println("请求路径: " + req.getRequestURI());
            out.println("服务器时间: " + now);
        }
    }
}
